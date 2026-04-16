package com.personclient.core.dao;

import java.util.List;

import org.springframework.data.domain.Page;

import com.personclientaccountmovement.dto.InfoClienteReqDTO;
import com.personclientaccountmovement.dto.InfoClienteResDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedReqDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* Contrato de acceso a datos de InfoCliente.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
public interface IInfoClienteDAO {

	InfoClienteResDTO saveInfoCliente(InfoClienteReqDTO request) throws GenericException;

	InfoClienteResDTO updateInfoCliente(InfoClienteReqDTO request) throws GenericException;

	Boolean deleteInfoCliente(ObjectIdDTO request) throws GenericException;
	
	UsuarioClienteUnifiedResDTO retrieveInfoCliente(ObjectIdDTO request) throws GenericException;

	List<UsuarioClienteUnifiedResDTO> listByInfoCliente(UsuarioClienteUnifiedReqDTO request) throws GenericException;

	Page<UsuarioClienteUnifiedResDTO> pageListByInfoCliente(PageDTO<UsuarioClienteUnifiedReqDTO> request) throws GenericException;
}
