package com.personclientaccountmovement.comp.handler.impl;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.personclientaccountmovement.comp.cons.CompPersonClientAccountMovementConstants;
import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.comp.bo.IPersonClientBO;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.integration.interfaces.IGenericProducer;
import com.personclientaccountmovement.integration.model.GenericProducerModel;
import com.personclientaccountmovement.integration.util.CommonUtil;

/**
* Despachador de operaciones de PersonClient.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service(CompPersonClientAccountMovementConstants.PERSON_CLIENT_HANDLER)
public class PersonClientHandler implements IGenericProducer{
	
	@Autowired
	private IPersonClientBO iPersonClientBO;

	//Se definen el Mapa que hace referencia a los metodos internos de la clase
	Map<String, String> methodMap = Map.ofEntries(
			//usuarios
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_INFO_USUARIO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_INFO_USUARIO_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_INFO_USUARIO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_INFO_USUARIO_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_INFO_USUARIO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_INFO_USUARIO_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_USUARIO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_USUARIO_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_INFO_USUARIO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_INFO_USUARIO_METHOD),
			
			//clientes
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_INFO_CLIENTE_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_INFO_CLIENTE_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_INFO_CLIENTE_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_INFO_CLIENTE_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_INFO_CLIENTE_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_INFO_CLIENTE_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_CLIENTE_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_CLIENTE_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_INFO_CLIENTE_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_INFO_CLIENTE_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_RETRIEVE_INFO_CLIENTE_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_RETRIEVE_INFO_CLIENTE_METHOD)
	);
	
	@Override
	public <P, R> R process(GenericProducerModel<P> request) throws GenericException {
		return CommonUtil.executeMethod(this, methodMap.get(request.getOption()), request);
	}

	//usuarios
	public <T,R> R saveInfoUsuario(GenericProducerModel<T> request) throws GenericException {
		return iPersonClientBO.saveInfoUsuario(request.getPayload());
	}

	public <T,R> R updateInfoUsuario(GenericProducerModel<T> request) throws GenericException {
		return iPersonClientBO.updateInfoUsuario(request.getPayload());
	}

	public <T,R> R deleteInfoUsuario(GenericProducerModel<T> request) throws GenericException {
		return iPersonClientBO.deleteInfoUsuario(request.getPayload());
	}

	public <T,R> R listByInfoUsuario(GenericProducerModel<T> request) throws GenericException {
		return iPersonClientBO.listByInfoUsuario(request.getPayload());
	}

	public <T,R> R pageListByInfoUsuario(GenericProducerModel<T> request) throws GenericException {
		return iPersonClientBO.pageListByInfoUsuario(request.getPayload());
	}

	//clientes
	public <T,R> R saveInfoCliente(GenericProducerModel<T> request) throws GenericException {
		return iPersonClientBO.saveInfoCliente(request.getPayload());
	}

	public <T,R> R updateInfoCliente(GenericProducerModel<T> request) throws GenericException {
		return iPersonClientBO.updateInfoCliente(request.getPayload());
	}

	public <T,R> R deleteInfoCliente(GenericProducerModel<T> request) throws GenericException {
		return iPersonClientBO.deleteInfoCliente(request.getPayload());
	}

	public <T,R> R listByInfoCliente(GenericProducerModel<T> request) throws GenericException {
		return iPersonClientBO.listByInfoCliente(request.getPayload());
	}

	public <T,R> R pageListByInfoCliente(GenericProducerModel<T> request) throws GenericException {
		return iPersonClientBO.pageListByInfoCliente(request.getPayload());
	}

	public <T,R> R retrieveInfoCliente(GenericProducerModel<T> request) throws GenericException {
		return iPersonClientBO.retrieveInfoCliente(request.getPayload());
	}

}
