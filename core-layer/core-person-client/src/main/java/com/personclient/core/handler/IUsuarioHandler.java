package com.personclient.core.handler;

import java.util.List;
import org.springframework.data.domain.Page;
import com.personclientaccountmovement.integration.dto.request.GenericRequestDTO;

import com.personclientaccountmovement.dto.InfoUsuarioResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* Contrato del manejador de usuario en el núcleo (orquestación hacia persistencia).
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
public interface IUsuarioHandler {

		
	public UsuarioClienteUnifiedResDTO saveInfoUsuario(
			GenericRequestDTO<?> request) throws GenericException;

	public UsuarioClienteUnifiedResDTO updateInfoUsuario(
			GenericRequestDTO<?> request) throws GenericException;

	public Boolean deleteInfoUsuario(
			GenericRequestDTO<?> request) throws GenericException;

	public Page<InfoUsuarioResDTO> pageListByInfoUsuario(
			GenericRequestDTO<?> request) throws GenericException;

	public List<InfoUsuarioResDTO> listByInfoUsuario(
			GenericRequestDTO<?> request) throws GenericException;

	UsuarioClienteUnifiedResDTO retrieveInfoUsuario(GenericRequestDTO<?> request) throws GenericException;

}
