package com.accountmovement.core.communication.kafka;

import java.util.concurrent.TimeUnit;

import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.requestreply.ReplyingKafkaTemplate;
import org.springframework.kafka.requestreply.RequestReplyFuture;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.integration.dto.response.GenericResponseDTO;
import com.personclientaccountmovement.integration.kafka.KafkaInteropEnvelope;

/**
* Cliente request-reply Kafka hacia PersonClient.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class PersonClientKafkaRequestReplyClient {

	private static final Logger log = LogManager.getLogger(PersonClientKafkaRequestReplyClient.class);

	private final ReplyingKafkaTemplate<String, String, String> replyingKafkaTemplate;
	private final ObjectMapper objectMapper = new ObjectMapper();
	private final String requestTopic;
	private final long replyTimeoutMs;

	public PersonClientKafkaRequestReplyClient(
			ReplyingKafkaTemplate<String, String, String> replyingKafkaTemplate,
			@Value("${kafka.interop.person-client.request-topic}") String requestTopic,
			@Value("${kafka.interop.reply-timeout-ms:30000}") long replyTimeoutMs) {
		this.replyingKafkaTemplate = replyingKafkaTemplate;
		this.requestTopic = requestTopic;
		this.replyTimeoutMs = replyTimeoutMs;
	}

	public GenericResponseDTO<?> request(String option, Object payload, String userRequest, String transactionId)
			throws GenericException {
		try {
			KafkaInteropEnvelope envelope = KafkaInteropEnvelope.builder()
					.transactionId(transactionId)
					.option(option)
					.userRequest(userRequest != null ? userRequest : "")
					.payloadJson(payload == null ? "null" : objectMapper.writeValueAsString(payload))
					.build();
			String body = objectMapper.writeValueAsString(envelope);
			ProducerRecord<String, String> record = new ProducerRecord<>(requestTopic, transactionId, body);
			RequestReplyFuture<String, String, String> future = replyingKafkaTemplate.sendAndReceive(record);
			var consumerRecord = future.get(replyTimeoutMs, TimeUnit.MILLISECONDS);
			if (consumerRecord == null || consumerRecord.value() == null) {
				throw new GenericException("Respuesta Kafka vacía para interop person-client",
						PersonClientAccountMovementConfigConstants.CODE_ERROR_GENERIC);
			}
			JavaType type = objectMapper.getTypeFactory()
					.constructParametricType(GenericResponseDTO.class, Object.class);
			return objectMapper.readValue(consumerRecord.value(), type);
		} catch (GenericException e) {
			throw e;
		} catch (Exception e) {
			log.error("Fallo Kafka request-reply person-client option={} transactionId={}", option, transactionId, e);
			throw new GenericException(e.getMessage(), PersonClientAccountMovementConfigConstants.CODE_ERROR_GENERIC);
		}
	}
}
