package com.personclient.core.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.personclientaccountmovement.dto.InfoUsuarioReqDTO;
import com.personclientaccountmovement.dto.InfoUsuarioResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedReqDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* DAO InfoUsuario
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public interface IInfoUsuarioDAO {
	public UsuarioClienteUnifiedResDTO saveInfoUsuario(
			UsuarioClienteUnifiedReqDTO request) throws GenericException;

	public UsuarioClienteUnifiedResDTO updateInfoUsuario(
			UsuarioClienteUnifiedReqDTO request) throws GenericException;

	public Boolean deleteInfoUsuario(ObjectIdDTO request) throws GenericException;

	public List<InfoUsuarioResDTO> listByInfoUsuario(
			InfoUsuarioReqDTO request) throws GenericException;

	public Page<InfoUsuarioResDTO> pageListByInfoUsuario(
			PageDTO<InfoUsuarioReqDTO> request) throws GenericException;

	UsuarioClienteUnifiedResDTO retrieveInfoUsuario(ObjectIdDTO request) throws GenericException;
}
