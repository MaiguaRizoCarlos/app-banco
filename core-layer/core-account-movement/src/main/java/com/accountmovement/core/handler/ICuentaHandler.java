package com.accountmovement.core.handler;

import java.util.List;

import org.springframework.data.domain.Page;

import com.personclientaccountmovement.dto.InfoCuentaUsuarioUnifiedResDTO;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.integration.dto.request.GenericRequestDTO;

/**
* Contrato del manejador de cuenta en el núcleo (orquestación hacia persistencia).
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
public interface ICuentaHandler {

	public InfoCuentaUsuarioUnifiedResDTO saveInfoCuenta(GenericRequestDTO<?> request) throws GenericException;

	public InfoCuentaUsuarioUnifiedResDTO updateInfoCuenta(GenericRequestDTO<?> request) throws GenericException;

	public Page<InfoCuentaUsuarioUnifiedResDTO> pageListByInfoCuenta(GenericRequestDTO<?> request) throws GenericException;

	public List<InfoCuentaUsuarioUnifiedResDTO> listByInfoCuenta(GenericRequestDTO<?> request) throws GenericException;

	public Boolean deleteInfoCuenta(GenericRequestDTO<?> request) throws GenericException;

	public Boolean validarInfoCuentaByUsuario(GenericRequestDTO<?> request) throws GenericException;
}
