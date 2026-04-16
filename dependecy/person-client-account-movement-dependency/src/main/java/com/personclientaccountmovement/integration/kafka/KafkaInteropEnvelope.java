package com.personclientaccountmovement.integration.kafka;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
* Sobre de mensaje para interoperabilidad vía Kafka.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KafkaInteropEnvelope {

	private String transactionId;
	private String option;
	private String userRequest;
	private String payloadJson;
}
