package com.personclient.repository.postgres.handler.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.ExampleMatcher.StringMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedReqDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclient.repository.postgres.dao.InfoClienteDAO;
import com.personclient.repository.postgres.entity.InfoCliente;
import com.personclient.repository.postgres.handler.IInfoClienteHandler;
import com.personclient.repository.postgres.utils.InfoClienteConverter;
import com.personclient.repository.postgres.utils.InfoClienteValidators;
import com.personclient.repository.postgres.utils.ResourceValidators;
import com.personclientaccountmovement.dto.InfoClienteReqDTO;
import com.personclientaccountmovement.dto.InfoClienteResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.enums.EnumStatus;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.support.ExceptionLogSupport;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
/**
* Implementación de persistencia y reglas de InfoCliente.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
@Transactional(rollbackFor = { GenericException.class })
public class InfoClienteHandlerImpl implements IInfoClienteHandler {

	@Autowired
	private ResourceValidators resourceValidators;

	@Autowired
	private InfoClienteValidators infoClienteValidators;

	@Autowired
	private InfoClienteDAO infoClienteDAO;

	@Autowired
	private InfoClienteConverter infoClienteConverter;

	Logger log = LogManager.getLogger(this.getClass());

	/**
	 * Persiste el registro indicado en la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public InfoClienteResDTO saveInfoCliente(InfoClienteReqDTO requestDTO) throws GenericException {
		log.info("Metodo repository saveInfoCliente iniciado");
		InfoClienteResDTO response = new InfoClienteResDTO();
		InfoCliente responseEntity;
		try {
			requestDTO.setEstado(EnumStatus.ACTIVE.toString());
			requestDTO.setFechaCreacion(new Date());

			infoClienteValidators.validarGuardarInfoCliente(requestDTO);

			InfoCliente request = infoClienteConverter.mappingInfoClienteReqDTOtoInfoClienteEntity(requestDTO);
			responseEntity = infoClienteDAO.save(request);

			response = infoClienteConverter.mappingInfoClienteEntitytoInfoClienteResDTO(responseEntity);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-person-repository", e);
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
	public InfoClienteResDTO updateInfoCliente(InfoClienteReqDTO requestDTO) throws GenericException {
		InfoClienteResDTO response = new InfoClienteResDTO();
		InfoClienteReqDTO requestActualDTO = new InfoClienteReqDTO();
		InfoCliente responseEntity;
		try {
			requestDTO.setFechaModificacion(new Date());
			requestActualDTO = infoClienteValidators.validarActualizarInfoCliente(requestDTO);
			requestActualDTO.setContrasena(requestDTO.getContrasena());
			requestActualDTO.setUsuarioModificacion(requestDTO.getUsuarioModificacion());
			InfoCliente request = infoClienteConverter.mappingInfoClienteReqDTOtoInfoClienteEntity(requestActualDTO);
			responseEntity = infoClienteDAO.save(request);
			response = infoClienteConverter.mappingInfoClienteEntitytoInfoClienteResDTO(responseEntity);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-person-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Realiza baja lógica u operación de borrado según reglas de negocio.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Boolean deleteInfoCliente(ObjectIdDTO requestDTO) throws GenericException {
		log.info("Metodo repository deleteInfoCliente iniciado");
		Boolean response = false;
		try {
			InfoCliente request = infoClienteValidators.validarEntidadInfoCliente(requestDTO);
			request.setEstado(EnumStatus.DELETE.toString());
			request.setFechaModificacion(new Date());
			infoClienteDAO.saveAndFlush(request);
			response = true;
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-person-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Realiza baja lógica u operación de borrado según reglas de negocio.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Boolean deleteInfoClienteByUsuarioId(ObjectIdDTO request) throws GenericException {
		log.info("Metodo repository deleteInfoClienteByUsuarioId iniciado");
		Boolean response = false;
		try {
			resourceValidators.validarObjectIdDTO(request);
			List<InfoCliente> listRequest = infoClienteDAO.findByUsuarioIdAndEstado(request.getObjectId(), EnumStatus.ACTIVE.toString());
			for (InfoCliente item : listRequest) {
				item.setEstado(EnumStatus.DELETE.toString());
				item.setFechaModificacion(new Date());
				infoClienteDAO.saveAndFlush(item);
			}
			response = true;
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-person-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Consulta listados filtrados según criterios de la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public List<UsuarioClienteUnifiedResDTO> listByInfoCliente(UsuarioClienteUnifiedReqDTO requestDto) throws GenericException {
		log.info("Metodo repository listByInfoCliente iniciado");
		List<UsuarioClienteUnifiedResDTO> response = new ArrayList<>();
		List<InfoCliente> responseEntity;
		try {
			infoClienteValidators.validarInfoClienteUnificado(requestDto);

			ExampleMatcher ignoringExampleMatcher = ExampleMatcher.matching()
					.withStringMatcher(StringMatcher.CONTAINING).withIgnoreCase();

			Example<InfoCliente> listFiltros = Example.of(
					infoClienteConverter.mappingUsuarioClienteUnifiedReqDTOtoInfoClienteEntity(requestDto),
					ignoringExampleMatcher);
			responseEntity = infoClienteDAO.findAll(listFiltros, Sort.by(Direction.ASC, InfoCliente.IDCLIENTEVALUE));
			response = responseEntity.stream()
					.map(item -> infoClienteConverter.mappingInfoClienteEntitytoUsuarioClienteUnifiedResDTO(item))
					.collect(Collectors.toList());
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-person-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Operación retrieveInfoCliente.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public UsuarioClienteUnifiedResDTO retrieveInfoCliente(ObjectIdDTO request) throws GenericException {
		log.info("Metodo repository retrieveInfoCliente iniciado");
		UsuarioClienteUnifiedResDTO response = new UsuarioClienteUnifiedResDTO();
		try {
			InfoCliente requestEntity = infoClienteValidators.validarEntidadInfoCliente(request);

			if (requestEntity == null) {
				throw new GenericException("El cliente con el id " + request.getObjectId() + " no existe", PersonClientAccountMovementConfigConstants.MISSING_VALUES);
			}
			
			response = infoClienteConverter.mappingInfoClienteEntitytoUsuarioClienteUnifiedResDTO(requestEntity);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-person-repository", e);
			throw e;
		}
		return response;
	}

	/**
	 * Consulta listados filtrados según criterios de la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public List<InfoClienteResDTO> listByInfoClienteOrigin(InfoClienteReqDTO requestDto) throws GenericException {
		log.info("Metodo repository listByInfoClienteOrigin iniciado");
		List<InfoClienteResDTO> response = new ArrayList<>();
		List<InfoCliente> responseEntity;
		try {
			infoClienteValidators.validarInfoCliente(requestDto);

			ExampleMatcher ignoringExampleMatcher = ExampleMatcher.matching()
					.withStringMatcher(StringMatcher.CONTAINING).withIgnoreCase();

			Example<InfoCliente> listFiltros = Example.of(
					infoClienteConverter.mappingInfoClienteReqDTOtoInfoClienteEntity(requestDto),
					ignoringExampleMatcher);
			responseEntity = infoClienteDAO.findAll(listFiltros, Sort.by(Direction.ASC, InfoCliente.IDCLIENTEVALUE));
			response = responseEntity.stream()
					.map(item -> infoClienteConverter.mappingInfoClienteEntitytoInfoClienteResDTO(item))
					.collect(Collectors.toList());
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-person-repository", e);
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
	public Page<UsuarioClienteUnifiedResDTO> pageListByInfoCliente(PageDTO<UsuarioClienteUnifiedReqDTO> requestDto)
			throws GenericException {
		log.info("Metodo repository pageListByInfoCliente iniciado");
		Page<UsuarioClienteUnifiedResDTO> response;
		Pageable pageable;
		try {
			resourceValidators.validarPagina(requestDto);

			ExampleMatcher ignoringExampleMatcher = ExampleMatcher.matching()
					.withStringMatcher(StringMatcher.CONTAINING).withIgnoreCase();

			Example<InfoCliente> example = Example.of(
					infoClienteConverter.mappingUsuarioClienteUnifiedReqDTOtoInfoClienteEntity(requestDto.getTabla()),
					ignoringExampleMatcher);

			if ((requestDto.getOrder() != null) && (requestDto.getOrderValue() != null)) {
				pageable = PageRequest.of(requestDto.getPage(), requestDto.getSize(),
						Sort.by(Sort.Direction.valueOf(requestDto.getOrder()), requestDto.getOrderValue()));
			} else {
				pageable = PageRequest.of(requestDto.getPage(), requestDto.getSize(), Direction.ASC,
						InfoCliente.IDCLIENTEVALUE);
			}

			Page<InfoCliente> responsePageEntity = infoClienteDAO.findAll(example, pageable);
			response = responsePageEntity.map(infoClienteConverter::mappingInfoClienteEntitytoUsuarioClienteUnifiedResDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-person-repository", e);
			throw e;
		}
		return response;
	}
}
