package com.personclientaccountmovement.integration.producer;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.integration.communication.IGenericMessageProducer;
import com.personclientaccountmovement.integration.dto.request.InternalRequestDTO;
import com.personclientaccountmovement.integration.dto.response.GenericResponseDTO;

/**
* Implementación de productor de mensajes Kafka asíncronos.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service("kafkaAsyncMessageProducer")
public class KafkaAsyncMessageProducer implements IGenericMessageProducer<InternalRequestDTO<?>, GenericResponseDTO<?>> {

	private static final Logger log = LogManager.getLogger(KafkaAsyncMessageProducer.class);

	@Override
	public GenericResponseDTO<?> sendMessage(InternalRequestDTO<?> request) throws GenericException {
		log.warn("kafkaAsyncMessageProducer no implementado; option={} transactionId={}", request.getOption(),
				request.getTransactionId());
		throw new GenericException(
				"Kafka ASYNC producer is not implemented in person-client-account-movement-dependency; use SYNC gRPC or extend this bean.",
				PersonClientAccountMovementConfigConstants.CODE_ERROR_GENERIC);
	}
}
