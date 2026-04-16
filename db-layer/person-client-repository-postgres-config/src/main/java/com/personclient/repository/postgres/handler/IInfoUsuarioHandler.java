package com.personclient.repository.postgres.handler;

import java.util.List;

import org.springframework.data.domain.Page;

import com.personclientaccountmovement.dto.InfoUsuarioReqDTO;
import com.personclientaccountmovement.dto.InfoUsuarioResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedReqDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* Contrato del manejador de InfoUsuario en repositorio.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
public interface IInfoUsuarioHandler {

	UsuarioClienteUnifiedResDTO saveInfoUsuario(UsuarioClienteUnifiedReqDTO request) throws GenericException;

	UsuarioClienteUnifiedResDTO updateInfoUsuario(UsuarioClienteUnifiedReqDTO request) throws GenericException;

	Boolean deleteInfoUsuario(ObjectIdDTO request) throws GenericException;

	List<InfoUsuarioResDTO> listByInfoUsuario(InfoUsuarioReqDTO request) throws GenericException;

	Page<InfoUsuarioResDTO> pageListByInfoUsuario(PageDTO<InfoUsuarioReqDTO> request) throws GenericException;

	UsuarioClienteUnifiedResDTO retrieveInfoUsuario(ObjectIdDTO request) throws GenericException;
}
