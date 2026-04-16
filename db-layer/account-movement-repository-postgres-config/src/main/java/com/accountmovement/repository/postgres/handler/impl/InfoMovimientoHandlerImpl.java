package com.accountmovement.repository.postgres.handler.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.domain.ExampleMatcher.StringMatcher;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.transaction.annotation.Transactional;

import com.personclientaccountmovement.dto.InfoMovimientoReqDTO;
import com.personclientaccountmovement.dto.InfoMovimientoCuentaResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.support.ExceptionLogSupport;
import com.accountmovement.repository.postgres.dao.InfoMovimientoDAO;
import com.accountmovement.repository.postgres.entity.InfoMovimiento;
import com.accountmovement.repository.postgres.handler.IInfoMovimientoHandler;
import com.accountmovement.repository.postgres.utils.InfoMovimientoConverter;
import com.accountmovement.repository.postgres.utils.InfoMovimientoValidators;
import com.accountmovement.repository.postgres.utils.ResourceValidators;
import com.accountmovement.repository.postgres.handler.IInfoCuentaHandler;
import com.personclientaccountmovement.dto.InfoCuentaReqDTO;
import com.personclientaccountmovement.dto.InfoCuentaResDTO;
import com.accountmovement.repository.postgres.entity.InfoCuenta;
import com.accountmovement.repository.postgres.utils.AdmiTipoMovimientoValidators;
import com.accountmovement.repository.postgres.entity.AdmiTipoMovimiento;
import com.personclientaccountmovement.dto.InfoMovimientoReporteResDTO;
import com.personclientaccountmovement.dto.InfoMovimientoReporteReqDTO;


/**
* Persistencia y reglas de negocio de movimientos de cuenta en PostgreSQL.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial 
* @since 15/04/2026
*/
@Service
@Transactional(rollbackFor = { GenericException.class })
public class InfoMovimientoHandlerImpl implements IInfoMovimientoHandler {

	Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private ResourceValidators resourceValidators;

	@Autowired
	private InfoMovimientoValidators infoMovimientoValidators;

	@Autowired
	private InfoMovimientoDAO infoMovimientoDAO;

	@Autowired
	private InfoMovimientoConverter infoMovimientoConverter;

	@Autowired
	private IInfoCuentaHandler infoCuentaHandler;

	@Autowired
	private AdmiTipoMovimientoValidators admiTipoMovimientoValidators;

	/**
	 * Registra un movimiento, actualiza el saldo de la cuenta y devuelve el DTO enriquecido.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial 
	 * @since 15/04/2026
	 */
	@Override
	public InfoMovimientoCuentaResDTO saveInfoMovimiento(InfoMovimientoReqDTO requestDTO) throws GenericException {
		log.info("Metodo repository saveInfoMovimiento iniciado");
		InfoMovimientoCuentaResDTO response = new InfoMovimientoCuentaResDTO();
		InfoMovimiento responseEntity = new InfoMovimiento();
		try {
			requestDTO.setFechaCreacion(new Date());
			BigDecimal saldoActual = BigDecimal.ZERO;
			AdmiTipoMovimiento admiTipoMovimiento = admiTipoMovimientoValidators.validarTipoMovimientoByNombre(requestDTO);
			requestDTO.setTipoMovimientoId(admiTipoMovimiento.getIdTipoMovimiento());
			responseEntity = infoMovimientoValidators.validarGuardarInfoMovimiento(requestDTO);
			InfoCuenta infoCuentas = infoMovimientoValidators.validarEntidadInfoCuentaByNumeroCuenta(requestDTO);
			requestDTO.setCuentaId(infoCuentas.getIdCuenta());
			saldoActual = infoCuentas.getSaldoActual();
			if(requestDTO.getTipoMovimientoNombre().contains("Retiro")) {
				infoMovimientoValidators.validarSaldoInsuficiente(saldoActual, requestDTO.getValor());
				requestDTO.setValor(infoMovimientoValidators.validarQuitarSaldo(requestDTO.getValor()));
			
			} else {
				infoMovimientoValidators.validarAgregarSaldo(requestDTO.getValor());
			}
			saldoActual = saldoActual.add(requestDTO.getValor());
				
			requestDTO.setSaldo(saldoActual);
			if (responseEntity == null) {
				InfoMovimiento request = infoMovimientoConverter
					.mappingInfoMovimientoReqDTOtoInfoMovimientoEntity(requestDTO);
				responseEntity = infoMovimientoDAO.save(request);
			} 
			
			infoCuentas.setSaldoActual(saldoActual);
			infoCuentas.setFechaModificacion(new Date());
			infoCuentas.setUsuarioModificacion(requestDTO.getUsuarioCreacion());
			infoCuentaHandler.updateInfoCuentaByMovimiento(infoCuentas);
			response = infoMovimientoConverter
					.mappingInfoMovimientoEntityInfoCuentatoInfoMovimientoCuentaResDTO(responseEntity, infoCuentas, admiTipoMovimiento);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-account-movement-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Actualiza un movimiento existente según el payload validado.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial 
	 * @since 15/04/2026
	 */
	@Override
	public InfoMovimientoCuentaResDTO updateInfoMovimiento(InfoMovimientoReqDTO requestDTO) throws GenericException {
		log.info("Metodo repository updateInfoMovimiento iniciado");
		InfoMovimientoCuentaResDTO response = new InfoMovimientoCuentaResDTO();
		InfoMovimiento responseEntity = new InfoMovimiento();
		try {
			AdmiTipoMovimiento admiTipoMovimiento = admiTipoMovimientoValidators.validarTipoMovimientoByNombre(requestDTO);
			requestDTO.setTipoMovimientoId(admiTipoMovimiento.getIdTipoMovimiento());
			InfoCuenta infoCuentas = infoMovimientoValidators.validarEntidadInfoCuentaByNumeroCuenta(requestDTO);
			requestDTO.setCuentaId(infoCuentas.getIdCuenta());
			InfoMovimiento request = infoMovimientoValidators.validarActualizarInfoMovimiento(requestDTO);
			request.setTipoMovimientoId(admiTipoMovimiento.getIdTipoMovimiento());
			request.setCuentaId(infoCuentas.getIdCuenta());
			request.setSaldo(infoCuentas.getSaldoActual().subtract(request.getValor()));
			request.setFechaCreacion(new Date());
			request.setUsuarioCreacion(requestDTO.getUsuarioCreacion());
			if(requestDTO.getTipoMovimientoNombre().contains("Retiro")) {
				infoMovimientoValidators.validarSaldoInsuficiente(request.getSaldo(), requestDTO.getValor());
				requestDTO.setValor(infoMovimientoValidators.validarQuitarSaldo(requestDTO.getValor()));
			} else {
				infoMovimientoValidators.validarAgregarSaldo(requestDTO.getValor());
			}
			BigDecimal saldoActual = request.getSaldo().add(requestDTO.getValor());
			request.setValor(requestDTO.getValor());
			request.setSaldo(saldoActual);
			responseEntity = infoMovimientoDAO.save(request);

			infoCuentas.setSaldoActual(saldoActual);
			infoCuentas.setFechaModificacion(new Date());
			infoCuentas.setUsuarioModificacion(requestDTO.getUsuarioCreacion());
			infoCuentaHandler.updateInfoCuentaByMovimiento(infoCuentas);
			response = infoMovimientoConverter
					.mappingInfoMovimientoEntityInfoCuentatoInfoMovimientoCuentaResDTO(responseEntity, infoCuentas, admiTipoMovimiento);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-account-movement-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Marca o persiste la baja del movimiento indicado por identificador.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial 
	 * @since 15/04/2026
	 */
	@Override
	public Boolean deleteInfoMovimiento(ObjectIdDTO requestDTO) throws GenericException {
		log.info("Metodo repository deleteInfoMovimiento iniciado");
		Boolean response = false;
		try {
			InfoMovimiento request = infoMovimientoValidators.validarEntidadInfoMovimiento(requestDTO);
			infoMovimientoDAO.saveAndFlush(request);
			response = true;
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-account-movement-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Lista movimientos aplicando filtros por ejemplo y orden por id de movimiento.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial 
	 * @since 15/04/2026
	 */
	@Override
	public List<InfoMovimientoCuentaResDTO> listByInfoMovimiento(InfoMovimientoReqDTO requestDto)
			throws GenericException {
				log.info("Metodo repository listByInfoMovimiento iniciado");
		List<InfoMovimientoCuentaResDTO> response = new ArrayList<>();
		List<InfoMovimiento> responseEntity = new ArrayList<>();
		try {
			infoMovimientoValidators.validarInfoMovimiento(requestDto);

			ExampleMatcher ignoringExampleMatcher = ExampleMatcher.matching()
					.withStringMatcher(StringMatcher.CONTAINING).withIgnoreCase();

			Example<InfoMovimiento> listFiltros = Example.of(infoMovimientoConverter
					.mappingInfoMovimientoReqDTOtoInfoMovimientoEntityList(requestDto),
					ignoringExampleMatcher);
			responseEntity = infoMovimientoDAO.findAll(listFiltros,
					Sort.by(Direction.ASC, InfoMovimiento.IDMOVIMIENTOVALUE));
			response = responseEntity.stream().map(
					item -> infoMovimientoConverter.mappingInfoMovimientoEntitytoInfoMovimientoCuentaResDTO(item))
					.collect(Collectors.toList());
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-account-movement-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Pagina movimientos con filtros dinámicos; la página es índice base 0 (primera página = 0).
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial 
	 * @since 15/04/2026
	 */
	@Override
	public Page<InfoMovimientoCuentaResDTO> pageListByInfoMovimiento(PageDTO<InfoMovimientoReqDTO> requestDto)
			throws GenericException {
				log.info("Metodo repository pageListByInfoMovimiento iniciado");
		Page<InfoMovimientoCuentaResDTO> response = null;
		Pageable pageable;
		try {
			resourceValidators.validarPagina(requestDto);
			ExampleMatcher ignoringExampleMatcher = ExampleMatcher.matching()
					.withStringMatcher(StringMatcher.CONTAINING).withIgnoreCase();

			Example<InfoMovimiento> example = Example.of(infoMovimientoConverter
					.mappingInfoMovimientoReqDTOtoInfoMovimientoEntityList(requestDto.getTabla()),
					ignoringExampleMatcher);
			
			if ((requestDto.getOrder() != null) && (requestDto.getOrderValue() != null)) {
				pageable = PageRequest.of(requestDto.getPage(), requestDto.getSize(),
						Sort.by(Sort.Direction.valueOf(requestDto.getOrder()), requestDto.getOrderValue()));
			} else {
				pageable = PageRequest.of(requestDto.getPage(), requestDto.getSize(),
						Sort.Direction.DESC, InfoMovimiento.IDMOVIMIENTOVALUE);
			}

			Page<InfoMovimiento> responsePageEntity = infoMovimientoDAO.findAll(example, pageable);
			response = responsePageEntity
					.map(infoMovimientoConverter::mappingInfoMovimientoEntitytoInfoMovimientoCuentaResDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-account-movement-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Movimientos de un usuario en un rango de fechas para reporte de estado de cuenta.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial 
	 * @since 15/04/2026
	 */
	@Override
	public List<InfoMovimientoReporteResDTO> listByInfoMovimientoReporte(InfoMovimientoReporteReqDTO requestDTO) throws GenericException {
		log.info("Metodo repository listByInfoMovimientoReporte iniciado");
		List<InfoMovimientoReporteResDTO> response = new ArrayList<>();
		try {
			requestDTO.setIdUsuario(requestDTO.getIdCliente());
			infoMovimientoValidators.validarInfoMovimientoReporte(requestDTO);
			Date fechaDesde = infoMovimientoConverter.fechaInicio(requestDTO.getFechaDesde());
			Date fechaHasta = infoMovimientoConverter.fechaFin(requestDTO.getFechaHasta());
			List<InfoMovimiento> movimientos = infoMovimientoDAO
					.listByInfoMovimientoReporte(requestDTO.getIdUsuario(), fechaDesde, fechaHasta);
			if(movimientos == null || movimientos.isEmpty()) {
				throw new GenericException("No se encontraron movimientos",10);
			}
			response = movimientos.stream().map(
					item -> infoMovimientoConverter.mappingInfoMovimientoEntitytoInfoMovimientoReporteResDTO(item))
					.collect(Collectors.toList());
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-account-movement-repository", e);
			throw e;
		}
		return response;
	}
}
