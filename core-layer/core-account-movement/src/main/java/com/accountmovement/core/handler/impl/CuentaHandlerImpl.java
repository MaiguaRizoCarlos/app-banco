package com.accountmovement.core.handler.impl;

import java.util.List;

import org.springframework.data.domain.Page;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.accountmovement.core.dao.IInfoCuentaDAO;
import com.accountmovement.core.handler.ICuentaHandler;
import com.accountmovement.core.support.InfoCuentaUsuarioEnrichmentService;
import com.accountmovement.repository.postgres.utils.InfoCuentaUnifiedPersistenceMapper;
import com.personclientaccountmovement.dto.InfoCuentaReqDTO;
import com.personclientaccountmovement.dto.InfoCuentaResDTO;
import com.personclientaccountmovement.dto.InfoCuentaUsuarioUnifiedReqDTO;
import com.personclientaccountmovement.dto.InfoCuentaUsuarioUnifiedResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.integration.dto.request.GenericRequestDTO;
import com.personclientaccountmovement.integration.util.CommonFormat;
import com.personclientaccountmovement.support.ExceptionLogSupport;

/**
* Handler implement de la entidad InfoCuenta
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class CuentaHandlerImpl implements ICuentaHandler {

	Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private IInfoCuentaDAO iInfoCuentaDAO;

	@Autowired
	private InfoCuentaUnifiedPersistenceMapper infoCuentaUnifiedPersistenceMapper;

	@Autowired
	private InfoCuentaUsuarioEnrichmentService infoCuentaUsuarioEnrichmentService;


	/**
	 * Persiste el registro indicado en la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public InfoCuentaUsuarioUnifiedResDTO saveInfoCuenta(GenericRequestDTO<?> request) throws GenericException {
		log.info("Metodo core saveInfoCuenta iniciado");
		try {
			InfoCuentaUsuarioUnifiedReqDTO payload = CommonFormat.objectMapping(request.getPayload(),
					InfoCuentaUsuarioUnifiedReqDTO.class);
			infoCuentaUsuarioEnrichmentService.requireUsuarioExistsForCuenta(payload.getUsuarioId());
			InfoCuentaReqDTO req = infoCuentaUnifiedPersistenceMapper.toPersistRequest(payload);
			InfoCuentaResDTO response = iInfoCuentaDAO.saveInfoCuenta(req);
			return infoCuentaUsuarioEnrichmentService.toUnified(response, payload.getUsuarioRequest());
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-account-movement", e);
			throw e;
		}
	}

	/**
	 * Actualiza el registro indicado en la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public InfoCuentaUsuarioUnifiedResDTO updateInfoCuenta(GenericRequestDTO<?> request) throws GenericException {
		log.info("Metodo core updateInfoCuenta iniciado");
		try {
			InfoCuentaUsuarioUnifiedReqDTO payload = CommonFormat.objectMapping(request.getPayload(),
					InfoCuentaUsuarioUnifiedReqDTO.class);
			if (payload.getUsuarioId() != null && payload.getUsuarioId() != 0) {
				infoCuentaUsuarioEnrichmentService.requireUsuarioExistsForCuenta(payload.getUsuarioId());
			}
			InfoCuentaReqDTO req = infoCuentaUnifiedPersistenceMapper.toPersistRequest(payload);
			InfoCuentaResDTO response = iInfoCuentaDAO.updateInfoCuenta(req);
			return infoCuentaUsuarioEnrichmentService.toUnified(response, payload.getUsuarioRequest());
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-account-movement", e);
			throw e;
		}
	}

	/**
	 * Consulta listados filtrados según criterios de la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public List<InfoCuentaUsuarioUnifiedResDTO> listByInfoCuenta(GenericRequestDTO<?> request) throws GenericException {
		log.info("Metodo core listByInfoCuenta iniciado");
		try {
			InfoCuentaUsuarioUnifiedReqDTO payload = CommonFormat.objectMapping(request.getPayload(),
					InfoCuentaUsuarioUnifiedReqDTO.class);
			InfoCuentaReqDTO requestDTO = infoCuentaUnifiedPersistenceMapper.toFilterRequest(payload);
			List<InfoCuentaResDTO> raw = iInfoCuentaDAO.listByInfoCuenta(requestDTO);
			return infoCuentaUsuarioEnrichmentService.toUnifiedList(raw, payload.getUsuarioRequest());
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-account-movement", e);
			throw e;
		}
	}

	/**
	 * Realiza baja lógica u operación de borrado según reglas de negocio.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Boolean deleteInfoCuenta(GenericRequestDTO<?> request) throws GenericException {
		log.info("Metodo core deleteInfoCuenta iniciado");
		Boolean response = false;
		ObjectIdDTO requestDTO = null;
		try {
			requestDTO = CommonFormat.objectMapping(request.getPayload(), ObjectIdDTO.class);
			response = iInfoCuentaDAO.deleteInfoCuenta(requestDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-account-movement", e);
			throw e;
		}
		return response;
	}

	/**
	 * Consulta paginada con filtros y orden aplicados.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Page<InfoCuentaUsuarioUnifiedResDTO> pageListByInfoCuenta(GenericRequestDTO<?> request)
			throws GenericException {
				log.info("Metodo core pageListByInfoCuenta iniciado");
		try {
			PageDTO<InfoCuentaUsuarioUnifiedReqDTO> pageUnified = CommonFormat.pageMapping(request.getPayload(),
					InfoCuentaUsuarioUnifiedReqDTO.class);
			PageDTO<InfoCuentaReqDTO> pageReq = new PageDTO<>();
			pageReq.setPage(pageUnified.getPage());
			pageReq.setSize(pageUnified.getSize());
			pageReq.setOrder(pageUnified.getOrder());
			pageReq.setOrderValue(pageUnified.getOrderValue());
			pageReq.setNombreFiltroCons(pageUnified.getNombreFiltroCons());
			pageReq.setValorFiltroCons(pageUnified.getValorFiltroCons());
			pageReq.setTabla(infoCuentaUnifiedPersistenceMapper.toFilterRequest(pageUnified.getTabla()));
			Page<InfoCuentaResDTO> response = iInfoCuentaDAO.pageListByInfoCuenta(pageReq);
			return infoCuentaUsuarioEnrichmentService.toUnifiedPage(response, pageUnified.getTabla().getUsuarioRequest());
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-account-movement", e);
			throw e;
		}
	}

	/**
	 * Valida reglas de negocio para la operación solicitada.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public  Boolean validarInfoCuentaByUsuario(GenericRequestDTO<?> request) throws GenericException {
		log.info("Metodo core validarInfoCuentaByUsuario iniciado");
		Boolean response = false;
		try {
			ObjectIdDTO payload = CommonFormat.objectMapping(request.getPayload(),
					ObjectIdDTO.class);
			response = iInfoCuentaDAO.validarInfoCuentaByUsuario(payload);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("core-account-movement", e);
			throw e;
		}
		return response;
	}
}
