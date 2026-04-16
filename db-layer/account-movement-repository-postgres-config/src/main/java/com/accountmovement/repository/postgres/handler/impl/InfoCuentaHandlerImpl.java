package com.accountmovement.repository.postgres.handler.impl;

import java.util.ArrayList;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.domain.ExampleMatcher.StringMatcher;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.transaction.annotation.Transactional;

import com.personclientaccountmovement.dto.InfoCuentaReqDTO;
import com.personclientaccountmovement.dto.InfoCuentaResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.enums.EnumStatus;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.support.ExceptionLogSupport;
import com.accountmovement.repository.postgres.dao.InfoCuentaDAO;
import com.accountmovement.repository.postgres.entity.InfoCuenta;
import com.accountmovement.repository.postgres.handler.IInfoCuentaHandler;
import com.accountmovement.repository.postgres.utils.InfoCuentaConverter;
import com.accountmovement.repository.postgres.utils.InfoCuentaValidators;
import com.accountmovement.repository.postgres.utils.ResourceValidators;
import com.accountmovement.repository.postgres.dao.InfoMovimientoDAO;
import com.accountmovement.repository.postgres.entity.InfoMovimiento;

/**
* Impl handler InfoCuenta
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
@Transactional(rollbackFor = { GenericException.class })
public class InfoCuentaHandlerImpl implements IInfoCuentaHandler {

	Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private ResourceValidators resourceValidators;

	@Autowired
	private InfoCuentaValidators infoCuentaValidators;

	@Autowired
	private InfoCuentaDAO infoCuentaDAO;

	@Autowired
	private InfoMovimientoDAO infoMovimientoDAO;

	@Autowired
	private InfoCuentaConverter infoCuentaConverter;

	/**
	 * Método que guarda un InfoCuenta
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public InfoCuentaResDTO saveInfoCuenta(InfoCuentaReqDTO requestDTO) throws GenericException {
		log.info("Metodo repository saveInfoCuenta iniciado");
		InfoCuentaResDTO response = new InfoCuentaResDTO();
		InfoCuenta responseEntity = new InfoCuenta();
		try {
			requestDTO.setEstado(EnumStatus.ACTIVE.toString());
			requestDTO.setFechaCreacion(new Date());

			responseEntity = infoCuentaValidators.validarGuardarInfoCuenta(requestDTO);

			if (responseEntity == null) {
				InfoCuenta request = infoCuentaConverter
					.mappingInfoCuentaReqDTOtoInfoCuentaEntity(requestDTO);
				responseEntity = infoCuentaDAO.save(request);
			} 
			
			response = infoCuentaConverter
					.mappingInfoCuentaEntitytoInfoCuentaResDTO(responseEntity);
			response.setTipoCuentaNombre(requestDTO.getTipoCuentaNombre());
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-account-movement-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Actualiza el registro indicado en la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public void updateInfoCuentaByMovimiento(InfoCuenta request) {
		log.info("Metodo repository updateInfoCuentaByMovimiento iniciado");
		infoCuentaDAO.save(request);
	}

	/**
	 * Método que actualiza un InfoCuenta
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public InfoCuentaResDTO updateInfoCuenta(InfoCuentaReqDTO requestDTO) throws GenericException {
		log.info("Metodo repository updateInfoCuenta iniciado");
		InfoCuentaResDTO response = new InfoCuentaResDTO();
		InfoCuenta responseEntity = new InfoCuenta();
		try {
			requestDTO.setFechaModificacion(new Date());
			InfoCuenta infoCuenta = infoCuentaValidators.validarActualizarInfoCuenta(requestDTO);
			BigDecimal saldoActual = infoCuenta.getSaldoActual();
			List<InfoMovimiento> listInfoMovimiento = infoMovimientoDAO.findByCuentaId(requestDTO.getIdCuenta());
			if(listInfoMovimiento != null && listInfoMovimiento.size() > 0) {
				if(infoCuenta.getSaldoInicial().compareTo(requestDTO.getSaldoInicial()) != 0) {
				    throw new GenericException("La cuenta tiene movimientos asociados. No se puede actualizar el saldo inicial", 10);
				} else {
					requestDTO.setSaldoActual(saldoActual);
				}
			} else {
				requestDTO.setSaldoActual(requestDTO.getSaldoInicial());
			}
			InfoCuenta request = infoCuentaConverter
					.mappingInfoCuentaReqDTOInfoCuentatoInfoCuentaEntity(infoCuenta, requestDTO);
			responseEntity = infoCuentaDAO.save(request);
			response = infoCuentaConverter
					.mappingInfoCuentaEntitytoInfoCuentaResDTO(responseEntity);
			response.setTipoCuentaNombre(requestDTO.getTipoCuentaNombre());
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-account-movement-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Método que elimina un InfoCuenta
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Boolean deleteInfoCuenta(ObjectIdDTO requestDTO) throws GenericException {
		log.info("Metodo repository deleteInfoCuenta iniciado");
		Boolean response = false;
		try {
			InfoCuenta request = infoCuentaValidators.validarCuentaTieneSaldo(requestDTO);
			request.setEstado(EnumStatus.DELETE.toString());
			request.setFechaModificacion(new Date());
			infoCuentaDAO.saveAndFlush(request);
			response = true;
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-account-movement-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Método que retorna la lista de InfoCuentas con filtros
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public List<InfoCuentaResDTO> listByInfoCuenta(InfoCuentaReqDTO requestDto)
			throws GenericException {
				log.info("Metodo repository listByInfoCuenta iniciado");
		List<InfoCuentaResDTO> response = new ArrayList<>();
		List<InfoCuenta> responseEntity = new ArrayList<>();
		try {
			infoCuentaValidators.validarInfoCuenta(requestDto);

			ExampleMatcher ignoringExampleMatcher = ExampleMatcher.matching()
					.withStringMatcher(StringMatcher.CONTAINING).withIgnoreCase();

			Example<InfoCuenta> listFiltros = Example.of(infoCuentaConverter
					.mappingInfoCuentaReqDTOtoInfoCuentaEntityList(requestDto),
					ignoringExampleMatcher);
			responseEntity = infoCuentaDAO.findAll(listFiltros,
					Sort.by(Direction.ASC, InfoCuenta.IDCUENTAVALUE));
			response = responseEntity.stream().map(
					item -> infoCuentaConverter.mappingInfoCuentaEntitytoInfoCuentaResDTO(item))
					.collect(Collectors.toList());
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-account-movement-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Método que retorna la paginación de una lista de InfoCuentas con
	 * filtros
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Page<InfoCuentaResDTO> pageListByInfoCuenta(PageDTO<InfoCuentaReqDTO> requestDto)
			throws GenericException {
				log.info("Metodo repository pageListByInfoCuenta iniciado");
		Page<InfoCuentaResDTO> response = null;
		Pageable pageable;
		try {
			resourceValidators.validarPagina(requestDto);

			ExampleMatcher ignoringExampleMatcher = ExampleMatcher.matching()
					.withStringMatcher(StringMatcher.CONTAINING).withIgnoreCase();

			Example<InfoCuenta> example = Example.of(infoCuentaConverter
					.mappingInfoCuentaReqDTOtoInfoCuentaEntityList(requestDto.getTabla()),
					ignoringExampleMatcher);

			if ((requestDto.getOrder() != null) && (requestDto.getOrderValue() != null)) {
				pageable = PageRequest.of(requestDto.getPage(), requestDto.getSize(),
						Sort.by(Sort.Direction.valueOf(requestDto.getOrder()), requestDto.getOrderValue()));
			} else {
				pageable = PageRequest.of(requestDto.getPage(), requestDto.getSize(),
						Sort.Direction.ASC, InfoCuenta.IDCUENTAVALUE);
			}

			Page<InfoCuenta> responsePageEntity = infoCuentaDAO.findAll(example, pageable);
			response = responsePageEntity
					.map(infoCuentaConverter::mappingInfoCuentaEntitytoInfoCuentaResDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-account-movement-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Valida si usuario tiene cuentas asociadas.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Boolean validarInfoCuentaByUsuario(ObjectIdDTO request) throws GenericException {
		log.info("Metodo repository validarInfoCuentaByUsuario iniciado");
		infoCuentaValidators.validarInfoCuentaByUsuario(request);
		return true;
	}
}
