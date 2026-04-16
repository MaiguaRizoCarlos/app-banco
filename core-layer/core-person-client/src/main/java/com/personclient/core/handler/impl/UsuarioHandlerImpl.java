package com.personclient.core.handler.impl;

import java.util.List;
import org.springframework.data.domain.Page;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.personclientaccountmovement.integration.dto.request.GenericRequestDTO;
import com.personclientaccountmovement.integration.util.CommonFormat;
import com.personclient.core.dao.IInfoUsuarioDAO;
import com.personclient.core.handler.IUsuarioHandler;
import com.personclientaccountmovement.dto.InfoUsuarioReqDTO;
import com.personclientaccountmovement.dto.InfoUsuarioResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedReqDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.support.ExceptionLogSupport;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
* Handler implement de la entidad InfoUsuario
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class UsuarioHandlerImpl implements IUsuarioHandler {

	@Autowired
	private IInfoUsuarioDAO iInfoUsuarioDAO;

	Logger log = LogManager.getLogger(this.getClass());

	/**
	 * Método para guardar un InfoUsuario
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public UsuarioClienteUnifiedResDTO saveInfoUsuario(
			GenericRequestDTO<?> request) throws GenericException {
		log.info("Metodo core saveInfoUsuario iniciado");
		UsuarioClienteUnifiedResDTO response = null;
		UsuarioClienteUnifiedReqDTO requestDTO = null;
		try {
			requestDTO = CommonFormat.objectMapping(request.getPayload(),
					UsuarioClienteUnifiedReqDTO.class);
			response = iInfoUsuarioDAO.saveInfoUsuario(requestDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-person-client", e);
			throw e;
		}
		return response;
	}

	/**
	 * Método para actualizar un InfoUsuario
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public UsuarioClienteUnifiedResDTO updateInfoUsuario(
			GenericRequestDTO<?> request) throws GenericException {
		log.info("Metodo core updateInfoUsuario iniciado");
		UsuarioClienteUnifiedResDTO response = null;
		UsuarioClienteUnifiedReqDTO requestDTO = null;
		try {
			requestDTO = CommonFormat.objectMapping(request.getPayload(),
					UsuarioClienteUnifiedReqDTO.class);
			response = iInfoUsuarioDAO.updateInfoUsuario(requestDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-person-client", e);
			throw e;
		}
		return response;
	}

	/**
	 * Método para retornar lista de InfoUsuario
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public List<InfoUsuarioResDTO> listByInfoUsuario(
			GenericRequestDTO<?> request) throws GenericException {
		log.info("Metodo core listByInfoUsuario iniciado");
		List<InfoUsuarioResDTO> response = null;
		InfoUsuarioReqDTO requestDTO = null;
		try {
			requestDTO = CommonFormat.objectMapping(request.getPayload(),
					InfoUsuarioReqDTO.class);
			response = iInfoUsuarioDAO.listByInfoUsuario(requestDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-person-client", e);
			throw e;
		}
		return response;
	}

	/**
	 * Método para eliminar un InfoUsuario
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Boolean deleteInfoUsuario(
			GenericRequestDTO<?> request) throws GenericException {
		log.info("Metodo core deleteInfoUsuario iniciado");
		Boolean response = false;
		ObjectIdDTO requestDTO = null;
		try {
			requestDTO = CommonFormat.objectMapping(request.getPayload(), ObjectIdDTO.class);
			response = iInfoUsuarioDAO.deleteInfoUsuario(requestDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-person-client", e);
			throw e;
		}
		return response;
	}


	/**
	 * Método para retornar lista paginada con filtros de InfoUsuario
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Page<InfoUsuarioResDTO> pageListByInfoUsuario(
			GenericRequestDTO<?> request) throws GenericException {
		log.info("Metodo core pageListByInfoUsuario iniciado");
		Page<InfoUsuarioResDTO> response = null;
		PageDTO<InfoUsuarioReqDTO> requestDTO = null;
		InfoUsuarioReqDTO requestDTOActive = null;
		try {

			requestDTO = CommonFormat.pageMapping(request.getPayload(),
			InfoUsuarioReqDTO.class);
			requestDTOActive = requestDTO.getTabla();
			requestDTO.setTabla(requestDTOActive);
			response = iInfoUsuarioDAO.pageListByInfoUsuario(requestDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-person-client", e);
			throw e;
		}

		return response;
	}

	/**
	 * Operación retrieveInfoUsuario.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public UsuarioClienteUnifiedResDTO retrieveInfoUsuario(GenericRequestDTO<?> request) throws GenericException {
		log.info("Metodo core retrieveInfoUsuario iniciado");
		try {
			ObjectIdDTO requestDTO = CommonFormat.objectMapping(request.getPayload(), ObjectIdDTO.class);
			return iInfoUsuarioDAO.retrieveInfoUsuario(requestDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-person-client", e);
			throw e;
		}
	}

}
