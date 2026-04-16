package com.personclient.core.communication.kafka;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.integration.dispatcher.AnythingDispatcher;
import com.personclientaccountmovement.integration.dto.request.GenericRequestDTO;
import com.personclientaccountmovement.integration.dto.response.GenericResponseDTO;
import com.personclientaccountmovement.integration.kafka.KafkaInteropEnvelope;

/**
* Listener Kafka para mensajes de interoperabilidad.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Component
public class PersonClientInteropKafkaListener {

	private static final Logger log = LogManager.getLogger(PersonClientInteropKafkaListener.class);

	private final ObjectMapper objectMapper = new ObjectMapper();
	private final AnythingDispatcher dispatcher;

	public PersonClientInteropKafkaListener(AnythingDispatcher dispatcher) {
		this.dispatcher = dispatcher;
	}

	@KafkaListener(
			topics = "${kafka.interop.person-client.request-topic}",
			containerFactory = "personClientInteropKafkaListenerContainerFactory")
	@SendTo
	public String onInteropRequest(String json) {
		try {
			KafkaInteropEnvelope envelope = objectMapper.readValue(json, KafkaInteropEnvelope.class);
			Object payload = envelope.getPayloadJson() == null || "null".equals(envelope.getPayloadJson()) ? null
					: objectMapper.readValue(envelope.getPayloadJson(), Object.class);
			GenericRequestDTO<Object> request = GenericRequestDTO.<Object>builder()
					.userRequest(envelope.getUserRequest())
					.payload(payload)
					.build();
			Object result = dispatcher.dispatch(envelope.getOption(), request);
			return objectMapper.writeValueAsString(GenericResponseDTO.success(result));
		} catch (GenericException e) {
			log.warn("Interop Kafka dispatch error: {}", e.getMessage());
			try {
				return objectMapper.writeValueAsString(GenericResponseDTO.of(
						PersonClientAccountMovementConfigConstants.STATUS_ERROR,
						e.getCodeError() != null ? e.getCodeError()
								: PersonClientAccountMovementConfigConstants.CODE_ERROR_GENERIC,
						e.getMessageError() != null ? e.getMessageError() : e.getMessage(),
						null));
			} catch (Exception ex) {
				log.error("Error serializing error response", ex);
				return "{\"status\":\"ERROR\",\"code\":500,\"message\":\"serialization error\",\"payload\":null}";
			}
		} catch (Exception e) {
			log.error("Interop Kafka listener failure", e);
			try {
				return objectMapper.writeValueAsString(GenericResponseDTO.of("ERROR", 500, e.getMessage(), null));
			} catch (Exception ex) {
				return "{\"status\":\"ERROR\",\"code\":500,\"message\":\"serialization error\",\"payload\":null}";
			}
		}
	}
}
