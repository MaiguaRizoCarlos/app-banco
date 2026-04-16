package com.accountmovement.core.bo.impl;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.accountmovement.core.bo.IPersonClientMessageProducer;
import com.accountmovement.core.communication.kafka.PersonClientKafkaRequestReplyClient;
import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.integration.dto.response.GenericResponseDTO;
import com.personclientaccountmovement.support.ExceptionLogSupport;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
* Implementación del productor de mensajes hacia PersonClient.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class IPersonClientMessageProducerImpl implements IPersonClientMessageProducer {

	Logger log = LogManager.getLogger(this.getClass());

	private static final String ORIGIN = "core-account-movement";

	private final PersonClientKafkaRequestReplyClient kafkaClient;
	private final ObjectMapper objectMapper = new ObjectMapper();

	@Autowired
	public IPersonClientMessageProducerImpl(PersonClientKafkaRequestReplyClient kafkaClient) {
		log.info("Metodo core IPersonClientMessageProducerImpl iniciado");
		this.kafkaClient = kafkaClient;
	}

	/**
	 * Operación retrieveInfoUsuario.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public UsuarioClienteUnifiedResDTO retrieveInfoUsuario(ObjectIdDTO data, String userRequestHint)
			throws GenericException {
				log.info("Metodo core retrieveInfoUsuario iniciado");
		try {
			GenericResponseDTO<?> responseDTO = kafkaClient.request(
					PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_RETRIEVE_INFO_USUARIO_METHOD,
					data,
					userRequestHint != null ? userRequestHint : ORIGIN,
					UUID.randomUUID().toString());
			if (responseDTO == null || responseDTO.getPayload() == null
					|| !"OK".equalsIgnoreCase(String.valueOf(responseDTO.getStatus()))) {
				throw new GenericException(
						responseDTO != null && responseDTO.getMessage() != null ? responseDTO.getMessage()
								: "Error en respuesta person-client por Kafka",
						responseDTO != null && responseDTO.getCode() != null ? responseDTO.getCode()
								: PersonClientAccountMovementConfigConstants.CODE_ERROR_GENERIC);
			}
			return objectMapper.convertValue(responseDTO.getPayload(), UsuarioClienteUnifiedResDTO.class);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-account-movement->person-client-kafka", e);
			throw e;
		}
	}
}
