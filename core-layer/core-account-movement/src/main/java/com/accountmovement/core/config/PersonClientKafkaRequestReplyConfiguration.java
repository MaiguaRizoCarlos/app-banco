package com.accountmovement.core.config;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.requestreply.ReplyingKafkaTemplate;

/**
* Configuración request-reply Kafka hacia PersonClient.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Configuration
@EnableKafka
public class PersonClientKafkaRequestReplyConfiguration {

	@Bean(name = "personClientEnrichmentExecutor")
	public Executor personClientEnrichmentExecutor() {
		return Executors.newFixedThreadPool(8, r -> {
			Thread t = new Thread(r, "person-client-enrichment");
			t.setDaemon(true);
			return t;
		});
	}

	@Bean
	public ProducerFactory<String, String> personClientInteropProducerFactory(
			@Value("${spring.kafka.bootstrap-servers}") String bootstrapServers) {
		Map<String, Object> props = new HashMap<>();
		props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
		props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
		props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
		props.put(ProducerConfig.ACKS_CONFIG, "all");
		return new DefaultKafkaProducerFactory<>(props);
	}

	@Bean
	public ConsumerFactory<String, String> personClientInteropReplyConsumerFactory(
			@Value("${spring.kafka.bootstrap-servers}") String bootstrapServers,
			@Value("${kafka.interop.person-client.reply-consumer-group}") String groupId) {
		Map<String, Object> props = new HashMap<>();
		props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
		props.put(ConsumerConfig.GROUP_ID_CONFIG, groupId);
		props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
		props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
		props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "latest");
		return new DefaultKafkaConsumerFactory<>(props);
	}

	@Bean
	public ConcurrentMessageListenerContainer<String, String> personClientInteropReplyContainer(
			ConsumerFactory<String, String> personClientInteropReplyConsumerFactory,
			@Value("${kafka.interop.person-client.reply-topic}") String replyTopic,
			@Value("${kafka.interop.person-client.reply-consumer-group}") String groupId) {
		ContainerProperties containerProperties = new ContainerProperties(replyTopic);
		containerProperties.setGroupId(groupId);
		return new ConcurrentMessageListenerContainer<>(personClientInteropReplyConsumerFactory,
				containerProperties);
	}

	@Bean
	public ReplyingKafkaTemplate<String, String, String> personClientReplyingKafkaTemplate(
			ProducerFactory<String, String> personClientInteropProducerFactory,
			ConcurrentMessageListenerContainer<String, String> personClientInteropReplyContainer,
			@Value("${kafka.interop.reply-timeout-ms:30000}") long replyTimeoutMs) {
		ReplyingKafkaTemplate<String, String, String> template = new ReplyingKafkaTemplate<>(
				personClientInteropProducerFactory, personClientInteropReplyContainer);
		template.setDefaultReplyTimeout(Duration.ofMillis(replyTimeoutMs));
		template.setSharedReplyTopic(true);
		return template;
	}
}
