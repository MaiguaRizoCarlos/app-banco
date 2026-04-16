package com.accountmovement.core.handler.impl;

import java.util.List;
import org.springframework.data.domain.Page;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.personclientaccountmovement.integration.dto.request.GenericRequestDTO;
import com.personclientaccountmovement.integration.util.CommonFormat;
import com.personclientaccountmovement.dto.InfoMovimientoReqDTO;
import com.personclientaccountmovement.dto.InfoMovimientoCuentaResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.enums.EnumStatus;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.support.ExceptionLogSupport;
import com.personclientaccountmovement.dto.InfoMovimientoReporteResDTO;
import com.personclientaccountmovement.dto.InfoMovimientoReporteReqDTO;
import com.accountmovement.core.dao.IInfoMovimientoDAO;
import com.accountmovement.core.handler.IMovimientoHandler;
import com.accountmovement.core.support.InfoMovimientoUsuarioEnrichmentService;

/**
* Handler implement de la entidad InfoMovimiento
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class MovimientoHandlerImpl implements IMovimientoHandler {

	Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private IInfoMovimientoDAO iInfoMovimientoDAO;

	@Autowired
	private InfoMovimientoUsuarioEnrichmentService infoMovimientoUsuarioEnrichmentService;

	/**
	 * Método para guardar un InfoMovimiento
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public InfoMovimientoCuentaResDTO saveInfoMovimiento(
			GenericRequestDTO<?> request) throws GenericException {
				log.info("Metodo core saveInfoMovimiento iniciado");
		InfoMovimientoCuentaResDTO response = null;
		InfoMovimientoReqDTO requestDTO = null;
		try {
			requestDTO = CommonFormat.objectMapping(request.getPayload(),
			InfoMovimientoReqDTO.class);
			response = iInfoMovimientoDAO.saveInfoMovimiento(requestDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-account-movement", e);
			throw e;
		}
		return response;
	}

	/**
	 * Método para actualizar un InfoMovimiento
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public InfoMovimientoCuentaResDTO updateInfoMovimiento(
			GenericRequestDTO<?> request) throws GenericException {
				log.info("Metodo core updateInfoMovimiento iniciado");
		InfoMovimientoCuentaResDTO response = null;
		InfoMovimientoReqDTO requestDTO = null;
		try {
			requestDTO = CommonFormat.objectMapping(request.getPayload(),
			InfoMovimientoReqDTO.class);
			response = iInfoMovimientoDAO.updateInfoMovimiento(requestDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-account-movement", e);
			throw e;
		}
		return response;
	}

	/**
	 * Método para retornar lista de InfoMovimiento
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public List<InfoMovimientoCuentaResDTO> listByInfoMovimiento(
			GenericRequestDTO<?> request) throws GenericException {
				log.info("Metodo core listByInfoMovimiento iniciado");
		List<InfoMovimientoCuentaResDTO> response = null;
		InfoMovimientoReqDTO requestDTO = null;
		try {
			requestDTO = CommonFormat.objectMapping(request.getPayload(),
					InfoMovimientoReqDTO.class);
		    requestDTO.setEstado(EnumStatus.ACTIVE.toString());
			response = iInfoMovimientoDAO.listByInfoMovimiento(requestDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-account-movement", e);
			throw e;
		}
		return response;
	}

	/**
	 * Método para eliminar un InfoMovimiento
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Boolean deleteInfoMovimiento(
			GenericRequestDTO<?> request) throws GenericException {
				log.info("Metodo core deleteInfoMovimiento iniciado");
		Boolean response = false;
		ObjectIdDTO requestDTO = null;
		try {
			requestDTO = CommonFormat.objectMapping(request.getPayload(), ObjectIdDTO.class);
			response = iInfoMovimientoDAO.deleteInfoMovimiento(requestDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-account-movement", e);
			throw e;
		}
		return response;
	}


	/**
	 * Método para retornar lista paginada con filtros de InfoMovimiento
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Page<InfoMovimientoCuentaResDTO> pageListByInfoMovimiento(
			GenericRequestDTO<?> request) throws GenericException {
				log.info("Metodo core pageListByInfoMovimiento iniciado");
		Page<InfoMovimientoCuentaResDTO> response = null;
		PageDTO<InfoMovimientoReqDTO> requestDTO = null;
		InfoMovimientoReqDTO requestDTOActive = null;
		try {

			requestDTO = CommonFormat.pageMapping(request.getPayload(),
			InfoMovimientoReqDTO.class);
			requestDTOActive = requestDTO.getTabla();
			requestDTO.setTabla(requestDTOActive);
			response = iInfoMovimientoDAO.pageListByInfoMovimiento(requestDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-account-movement", e);
			throw e;
		}

		return response;
	}

	/**
	 * Lista reportes de movimiento y agregar la respuesta con datos de usuario cuando aplica.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public List<InfoMovimientoReporteResDTO> listByInfoMovimientoReporte(
			GenericRequestDTO<?> request) throws GenericException {
				log.info("Metodo core listByInfoMovimientoReporte iniciado");
		List<InfoMovimientoReporteResDTO> response = null;
		InfoMovimientoReporteReqDTO requestDTO = null;
		try {
			requestDTO = CommonFormat.objectMapping(request.getPayload(), InfoMovimientoReporteReqDTO.class);
			response = iInfoMovimientoDAO.listByInfoMovimientoReporte(requestDTO);
			if (response != null && !response.isEmpty()) {
				response = infoMovimientoUsuarioEnrichmentService.toUnifiedList(response, request.getUserRequest());
			}
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-account-movement", e);
			throw e;
		}
		return response;
	}
}
