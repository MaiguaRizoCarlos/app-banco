package com.personclientaccountmovement.comp.handler.impl;

import java.util.Map;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.personclientaccountmovement.comp.bo.IAccountMovementBO;
import com.personclientaccountmovement.comp.cons.CompPersonClientAccountMovementConstants;
import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.integration.interfaces.IGenericProducer;
import com.personclientaccountmovement.integration.model.GenericProducerModel;
import com.personclientaccountmovement.integration.util.CommonUtil;
/**
* Despachador de operaciones de AccountMovement.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service(CompPersonClientAccountMovementConstants.ACCOUNT_MOVEMENT_HANDLER)
@Primary
public class AccountMovementHandler implements IGenericProducer{
	
	@Autowired
	private IAccountMovementBO iAdminConfigLoggingBO;

	//Se definen el Mapa que hace referencia a los metodos internos de la clase
	Map<String, String> methodMap = Map.ofEntries(
			//admitypomovimiento
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_ADMI_TIPO_MOVIMIENTO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_ADMI_TIPO_MOVIMIENTO_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_ADMI_TIPO_MOVIMIENTO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_ADMI_TIPO_MOVIMIENTO_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_ADMI_TIPO_MOVIMIENTO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_ADMI_TIPO_MOVIMIENTO_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_ADMI_TIPO_MOVIMIENTO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_ADMI_TIPO_MOVIMIENTO_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_ADMI_TIPO_MOVIMIENTO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_ADMI_TIPO_MOVIMIENTO_METHOD),
			
			//admitypocuenta
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_ADMI_TIPO_CUENTA_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_ADMI_TIPO_CUENTA_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_ADMI_TIPO_CUENTA_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_ADMI_TIPO_CUENTA_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_ADMI_TIPO_CUENTA_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_ADMI_TIPO_CUENTA_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_ADMI_TIPO_CUENTA_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_ADMI_TIPO_CUENTA_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_ADMI_TIPO_CUENTA_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_ADMI_TIPO_CUENTA_METHOD),
			
			//infomovimiento
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_INFO_MOVIMIENTO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_INFO_MOVIMIENTO_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_INFO_MOVIMIENTO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_INFO_MOVIMIENTO_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_INFO_MOVIMIENTO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_INFO_MOVIMIENTO_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_MOVIMIENTO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_MOVIMIENTO_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_INFO_MOVIMIENTO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_INFO_MOVIMIENTO_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_MOVIMIENTO_REPORTE_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_MOVIMIENTO_REPORTE_METHOD),
			
			//infocuenta
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_INFO_CUENTA_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_INFO_CUENTA_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_INFO_CUENTA_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_INFO_CUENTA_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_INFO_CUENTA_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_INFO_CUENTA_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_CUENTA_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_CUENTA_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_INFO_CUENTA_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_INFO_CUENTA_METHOD),
			Map.entry(PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_VALIDAR_INFO_CUENTA_BY_USUARIO_METHOD, PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_VALIDAR_INFO_CUENTA_BY_USUARIO_METHOD)		
	);
	
	@Override
	public <P, R> R process(GenericProducerModel<P> request) throws GenericException {
		return CommonUtil.executeMethod(this, methodMap.get(request.getOption()), request);
	}

	//admitypomovimiento
	public <T,R> R saveAdmiTipoMovimiento(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.saveAdmiTipoMovimiento(request.getPayload());
	}

	public <T,R> R updateAdmiTipoMovimiento(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.updateAdmiTipoMovimiento(request.getPayload());
	}

	public <T,R> R deleteAdmiTipoMovimiento(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.deleteAdmiTipoMovimiento(request.getPayload());
	}

	public <T,R> R listByAdmiTipoMovimiento(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.listByAdmiTipoMovimiento(request.getPayload());
	}

	public <T,R> R pageListByAdmiTipoMovimiento(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.pageListByAdmiTipoMovimiento(request.getPayload());
	}

	//admitypocuenta
	public <T,R> R saveAdmiTipoCuenta(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.saveAdmiTipoCuenta(request.getPayload());
	}

	public <T,R> R updateAdmiTipoCuenta(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.updateAdmiTipoCuenta(request.getPayload());
	}

	public <T,R> R deleteAdmiTipoCuenta(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.deleteAdmiTipoCuenta(request.getPayload());
	}

	public <T,R> R listByAdmiTipoCuenta(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.listByAdmiTipoCuenta(request.getPayload());
	}

	public <T,R> R pageListByAdmiTipoCuenta(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.pageListByAdmiTipoCuenta(request.getPayload());
	}

	//infomovimiento
	public <T,R> R saveInfoMovimiento(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.saveInfoMovimiento(request.getPayload());
	}

	public <T,R> R updateInfoMovimiento(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.updateInfoMovimiento(request.getPayload());
	}
	
	public <T,R> R deleteInfoMovimiento(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.deleteInfoMovimiento(request.getPayload());
	}

	public <T,R> R listByInfoMovimiento(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.listByInfoMovimiento(request.getPayload());
	}

	public <T,R> R pageListByInfoMovimiento(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.pageListByInfoMovimiento(request.getPayload());
	}

	public <T,R> R listByInfoMovimientoReporte(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.listByInfoMovimientoReporte(request.getPayload());
	}

	//infocuenta
	public <T,R> R saveInfoCuenta(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.saveInfoCuenta(request.getPayload());
	}

	public <T,R> R updateInfoCuenta(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.updateInfoCuenta(request.getPayload());
	}
	
	public <T,R> R deleteInfoCuenta(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.deleteInfoCuenta(request.getPayload());
	}

	public <T,R> R listByInfoCuenta(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.listByInfoCuenta(request.getPayload());
	}
	
	public <T,R> R pageListByInfoCuenta(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.pageListByInfoCuenta(request.getPayload());
	}

	public <T,R> R validarInfoCuentaByUsuario(GenericProducerModel<T> request) throws GenericException {
		return iAdminConfigLoggingBO.validarInfoCuentaByUsuario(request.getPayload());
	}
	

}