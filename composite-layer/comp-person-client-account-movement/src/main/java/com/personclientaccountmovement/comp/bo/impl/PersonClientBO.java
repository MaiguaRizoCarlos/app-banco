package com.personclientaccountmovement.comp.bo.impl;

import java.util.UUID;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.personclientaccountmovement.comp.bo.IPersonClientBO;
import com.personclientaccountmovement.comp.cons.CompPersonClientAccountMovementConstants;
import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.dto.PageDTO;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.personclientaccountmovement.dto.InfoClienteReqDTO;
import com.personclientaccountmovement.dto.InfoUsuarioReqDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedReqDTO;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.integration.enums.EnumRequestType;
import com.personclientaccountmovement.integration.interfaces.IGenericProducer;
import com.personclientaccountmovement.integration.model.GenericProducerModel;

/**
* Lógica de negocio compuesta para PersonClient.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class PersonClientBO implements IPersonClientBO {

	Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private BeanFactory factory;

	private IGenericProducer producer;


	//InfoUsuario
	
	/**
	 * Persiste el registro indicado en la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public <T, R> R saveInfoUsuario(T data) throws GenericException {
		log.info("Metodo bo saveInfoUsuario iniciado");
		producer = (IGenericProducer) factory.getBean(CompPersonClientAccountMovementConstants.MESSAGE_PRODUCER);
		UsuarioClienteUnifiedReqDTO payload = (UsuarioClienteUnifiedReqDTO) data;
		GenericProducerModel<Object> producerModel = GenericProducerModel.<Object>builder()
				.type(EnumRequestType.SYNC)
				.transactionId(UUID.randomUUID().toString())
				.option(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_INFO_USUARIO_METHOD)
				.payload(payload)
				.service(CompPersonClientAccountMovementConstants.PERSON_CLIENTE_MAP)
				.build();
		return (R) producer.process(producerModel);
	}

	
	/**
	 * Actualiza el registro indicado en la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public <T, R> R updateInfoUsuario(T data) throws GenericException {
		log.info("Metodo bo updateInfoUsuario iniciado");
		producer = (IGenericProducer) factory.getBean(CompPersonClientAccountMovementConstants.MESSAGE_PRODUCER);
		UsuarioClienteUnifiedReqDTO payload = (UsuarioClienteUnifiedReqDTO) data;
		GenericProducerModel<Object> producerModel = GenericProducerModel.<Object>builder()
				.type(EnumRequestType.SYNC)
				.transactionId(UUID.randomUUID().toString())
				.option(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_INFO_USUARIO_METHOD)
				.payload(payload)
				.service(CompPersonClientAccountMovementConstants.PERSON_CLIENTE_MAP)
				.build();
		return (R) producer.process(producerModel);
	}

	
	/**
	 * Realiza baja lógica u operación de borrado según reglas de negocio.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public <T, R> R deleteInfoUsuario(T data) throws GenericException {
		log.info("Metodo bo deleteInfoUsuario iniciado");
		producer = (IGenericProducer) factory.getBean(CompPersonClientAccountMovementConstants.MESSAGE_PRODUCER);
		ObjectIdDTO payload = (ObjectIdDTO) data;
		GenericProducerModel<Object> producerModel = GenericProducerModel.<Object>builder()
				.type(EnumRequestType.SYNC)
				.transactionId(UUID.randomUUID().toString())
				.option(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_INFO_USUARIO_METHOD)
				.payload(payload)
				.service(CompPersonClientAccountMovementConstants.PERSON_CLIENTE_MAP)
				.build();
		return (R) producer.process(producerModel);
	}

	
	/**
	 * Consulta listados filtrados según criterios de la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public <T, R> R listByInfoUsuario(T data) throws GenericException {
		log.info("Metodo bo listByInfoUsuario iniciado");
		producer = (IGenericProducer) factory.getBean(CompPersonClientAccountMovementConstants.MESSAGE_PRODUCER);
		InfoUsuarioReqDTO payload = (InfoUsuarioReqDTO) data;
		GenericProducerModel<Object> producerModel = GenericProducerModel.<Object>builder()
				.type(EnumRequestType.SYNC)
				.transactionId(UUID.randomUUID().toString())
				.option(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_USUARIO_METHOD)
				.payload(payload)
				.service(CompPersonClientAccountMovementConstants.PERSON_CLIENTE_MAP)
				.build();
		return (R) producer.process(producerModel);
	}

	
	/**
	 * Consulta paginada con filtros y orden aplicados.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public <T, R> R pageListByInfoUsuario(T data) throws GenericException {
		log.info("Metodo bo pageListByInfoUsuario iniciado");
		producer = (IGenericProducer) factory.getBean(CompPersonClientAccountMovementConstants.MESSAGE_PRODUCER);
		PageDTO<InfoUsuarioReqDTO> payload = (PageDTO<InfoUsuarioReqDTO>) data;
		GenericProducerModel<Object> producerModel = GenericProducerModel.<Object>builder()
				.type(EnumRequestType.SYNC)
				.transactionId(UUID.randomUUID().toString())
				.option(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_INFO_USUARIO_METHOD)
				.payload(payload)
				.service(CompPersonClientAccountMovementConstants.PERSON_CLIENTE_MAP)
				.build();
		return (R) producer.process(producerModel);
	}

	//InfoCliente
	
	/**
	 * Persiste el registro indicado en la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public <T, R> R saveInfoCliente(T data) throws GenericException {
		log.info("Metodo bo saveInfoCliente iniciado");
		producer = (IGenericProducer) factory.getBean(CompPersonClientAccountMovementConstants.MESSAGE_PRODUCER);
		InfoClienteReqDTO payload = (InfoClienteReqDTO) data;
		GenericProducerModel<Object> producerModel = GenericProducerModel.<Object>builder()
				.type(EnumRequestType.SYNC)
				.transactionId(UUID.randomUUID().toString())
				.option(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_INFO_CLIENTE_METHOD)
				.payload(payload)
				.service(CompPersonClientAccountMovementConstants.PERSON_CLIENTE_MAP)
				.build();
		return (R) producer.process(producerModel);
	}

	
	/**
	 * Actualiza el registro indicado en la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public <T, R> R updateInfoCliente(T data) throws GenericException {
		log.info("Metodo bo updateInfoCliente iniciado");
		producer = (IGenericProducer) factory.getBean(CompPersonClientAccountMovementConstants.MESSAGE_PRODUCER);
		InfoClienteReqDTO payload = (InfoClienteReqDTO) data;
		GenericProducerModel<Object> producerModel = GenericProducerModel.<Object>builder()
				.type(EnumRequestType.SYNC)
				.transactionId(UUID.randomUUID().toString())
				.option(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_INFO_CLIENTE_METHOD)
				.payload(payload)
				.service(CompPersonClientAccountMovementConstants.PERSON_CLIENTE_MAP)
				.build();
		return (R) producer.process(producerModel);
	}

	
	/**
	 * Realiza baja lógica u operación de borrado según reglas de negocio.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public <T, R> R deleteInfoCliente(T data) throws GenericException {
		log.info("Metodo bo deleteInfoCliente iniciado");
		producer = (IGenericProducer) factory.getBean(CompPersonClientAccountMovementConstants.MESSAGE_PRODUCER);
		ObjectIdDTO payload = (ObjectIdDTO) data;
		GenericProducerModel<Object> producerModel = GenericProducerModel.<Object>builder()
				.type(EnumRequestType.SYNC)
				.transactionId(UUID.randomUUID().toString())
				.option(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_INFO_CLIENTE_METHOD)
				.payload(payload)
				.service(CompPersonClientAccountMovementConstants.PERSON_CLIENTE_MAP)
				.build();
		return (R) producer.process(producerModel);
	}

	
	/**
	 * Operación retrieveInfoCliente.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public <T, R> R retrieveInfoCliente(T data) throws GenericException {
		log.info("Metodo bo retrieveInfoCliente iniciado");
		producer = (IGenericProducer) factory.getBean(CompPersonClientAccountMovementConstants.MESSAGE_PRODUCER);
		ObjectIdDTO payload = (ObjectIdDTO) data;
		GenericProducerModel<Object> producerModel = GenericProducerModel.<Object>builder()
				.type(EnumRequestType.SYNC)
				.transactionId(UUID.randomUUID().toString())
				.option(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_RETRIEVE_INFO_CLIENTE_METHOD)
				.payload(payload)
				.service(CompPersonClientAccountMovementConstants.PERSON_CLIENTE_MAP)
				.build();
		return (R) producer.process(producerModel);
	}

	
	/**
	 * Consulta listados filtrados según criterios de la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public <T, R> R listByInfoCliente(T data) throws GenericException {
		log.info("Metodo bo listByInfoCliente iniciado");
		producer = (IGenericProducer) factory.getBean(CompPersonClientAccountMovementConstants.MESSAGE_PRODUCER);
		UsuarioClienteUnifiedReqDTO payload = (UsuarioClienteUnifiedReqDTO) data;
		GenericProducerModel<Object> producerModel = GenericProducerModel.<Object>builder()
				.type(EnumRequestType.SYNC)
				.transactionId(UUID.randomUUID().toString())
				.option(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_CLIENTE_METHOD)
				.payload(payload)
				.service(CompPersonClientAccountMovementConstants.PERSON_CLIENTE_MAP)
				.build();
		return (R) producer.process(producerModel);
	}

	
	/**
	 * Consulta paginada con filtros y orden aplicados.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public <T, R> R pageListByInfoCliente(T data) throws GenericException {
		log.info("Metodo bo pageListByInfoCliente iniciado");
		producer = (IGenericProducer) factory.getBean(CompPersonClientAccountMovementConstants.MESSAGE_PRODUCER);
		PageDTO<UsuarioClienteUnifiedReqDTO> payload = (PageDTO<UsuarioClienteUnifiedReqDTO>) data;
		GenericProducerModel<Object> producerModel = GenericProducerModel.<Object>builder()
				.type(EnumRequestType.SYNC)
				.transactionId(UUID.randomUUID().toString())
				.option(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_INFO_CLIENTE_METHOD)
				.payload(payload)
				.service(CompPersonClientAccountMovementConstants.PERSON_CLIENTE_MAP)
				.build();
		return (R) producer.process(producerModel);
	}
}
