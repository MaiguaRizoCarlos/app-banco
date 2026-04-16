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

import com.personclient.repository.postgres.dao.InfoUsuarioDAO;
import com.personclient.repository.postgres.entity.InfoUsuario;
import com.personclient.repository.postgres.handler.IInfoClienteHandler;
import com.personclient.repository.postgres.handler.IInfoUsuarioHandler;
import com.personclient.repository.postgres.utils.InfoClienteConverter;
import com.personclient.repository.postgres.utils.InfoClienteValidators;
import com.personclient.repository.postgres.utils.InfoUsuarioConverter;
import com.personclient.repository.postgres.utils.InfoUsuarioValidators;
import com.personclient.repository.postgres.utils.ResourceValidators;
import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.dto.InfoClienteReqDTO;
import com.personclientaccountmovement.dto.InfoClienteResDTO;
import com.personclientaccountmovement.dto.InfoUsuarioReqDTO;
import com.personclientaccountmovement.dto.InfoUsuarioResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedReqDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.enums.EnumStatus;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.support.ExceptionLogSupport;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
/**
* Implementación de persistencia y reglas de InfoUsuario.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
@Transactional(rollbackFor = { GenericException.class })
public class InfoUsuarioHandlerImpl implements IInfoUsuarioHandler {

	@Autowired
	private ResourceValidators resourceValidators;

	@Autowired
	private InfoUsuarioValidators infoUsuarioValidators;

	@Autowired
	private InfoClienteValidators infoClienteValidators;

	@Autowired
	private InfoUsuarioDAO infoUsuarioDAO;

	@Autowired
	private InfoUsuarioConverter infoUsuarioConverter;

	@Autowired
	private InfoClienteConverter infoClienteConverter;

	@Autowired
	private IInfoClienteHandler infoClienteHandler;

	Logger log = LogManager.getLogger(this.getClass());

	/**
	 * Persiste el registro indicado en la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public UsuarioClienteUnifiedResDTO saveInfoUsuario(UsuarioClienteUnifiedReqDTO usuarioClienteUnifiedReqDTO) throws GenericException {
		log.info("Metodo repository saveInfoUsuario iniciado");
		UsuarioClienteUnifiedResDTO response = new UsuarioClienteUnifiedResDTO();
		try {
			infoUsuarioValidators.validarUsuarioClienteUnifiedReqDTO(usuarioClienteUnifiedReqDTO);
			InfoUsuarioReqDTO usuarioReq = infoUsuarioConverter.toInfoUsuarioReqForUnifiedAlta(usuarioClienteUnifiedReqDTO);
			usuarioReq.setUsuarioCreacion(usuarioClienteUnifiedReqDTO.getUserRequest());
			usuarioReq.setFechaCreacion(new Date());
			usuarioReq.setEstado(EnumStatus.ACTIVE.toString());
			infoUsuarioValidators.validarGuardarInfoUsuario(usuarioReq);

			InfoUsuario usuarioEntity = infoUsuarioConverter.mappingInfoUsuarioReqDTOtoInfoUsuarioEntity(usuarioReq);
			InfoUsuario usuarioGuardado = infoUsuarioDAO.save(usuarioEntity);
			InfoUsuarioResDTO usuarioRes = infoUsuarioConverter.mappingInfoUsuarioEntitytoInfoUsuarioResDTO(usuarioGuardado);
			InfoClienteReqDTO clienteReq = infoClienteConverter.mappingUsuarioClienteUnifiedReqDTOtoInfoClienteReqDTO(usuarioRes, usuarioClienteUnifiedReqDTO);
			InfoClienteResDTO clienteRes = infoClienteHandler.saveInfoCliente(clienteReq);
			response = infoUsuarioConverter.toUsuarioClienteUnifiedRes(usuarioRes, clienteRes.getIdCliente(),
					clienteRes.getContrasena());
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
	public UsuarioClienteUnifiedResDTO updateInfoUsuario(UsuarioClienteUnifiedReqDTO usuarioClienteUnifiedReqDTO) throws GenericException {
		log.info("Metodo repository updateInfoUsuario iniciado");
		try {
			infoUsuarioValidators.validarActualizarUsuarioClienteUnifiedReqDTO(usuarioClienteUnifiedReqDTO);
			Date ahora = new Date();
			String user = usuarioClienteUnifiedReqDTO.getUserRequest() != null && !usuarioClienteUnifiedReqDTO.getUserRequest().isBlank()
					? usuarioClienteUnifiedReqDTO.getUserRequest()
					: null;

			InfoUsuario usuarioEnt = infoUsuarioDAO.findById(usuarioClienteUnifiedReqDTO.getIdUsuario()).orElse(null);
			if (usuarioEnt == null) {
				throw new GenericException("Usuario no encontrado", PersonClientAccountMovementConfigConstants.MISSING_VALUES);
			}
			InfoUsuarioResDTO usuarioDb = infoUsuarioConverter.mappingInfoUsuarioEntitytoInfoUsuarioResDTO(usuarioEnt);

			InfoUsuarioResDTO usuarioRes = usuarioDb;
			if (infoUsuarioValidators.usuarioPerfilCambia(usuarioDb, usuarioClienteUnifiedReqDTO)) {
				InfoUsuarioReqDTO uu = infoUsuarioConverter.toInfoUsuarioReqForUnifiedUpdate(usuarioDb, usuarioClienteUnifiedReqDTO);
				uu.setUsuarioModificacion(usuarioClienteUnifiedReqDTO.getUserRequest());
				uu.setFechaModificacion(new Date());
				infoUsuarioValidators.validarActualizarInfoUsuario(uu);
				InfoUsuario request = infoUsuarioConverter.mappingInfoUsuarioReqDTOtoInfoUsuarioEntity(uu);
				InfoUsuario saved = infoUsuarioDAO.save(request);
				usuarioRes = infoUsuarioConverter.mappingInfoUsuarioEntitytoInfoUsuarioResDTO(saved);
			}

			List<InfoClienteResDTO> clientes = infoClienteHandler.listByInfoClienteOrigin(
					InfoClienteReqDTO.builder().usuarioId(usuarioClienteUnifiedReqDTO.getIdUsuario()).build());
			InfoClienteResDTO clienteDb = infoClienteValidators.resolverClienteObjetivo(clientes, usuarioClienteUnifiedReqDTO.getIdCliente());

			InfoClienteResDTO clienteRes = clienteDb;
			if (infoClienteValidators.contrasenaCambia(clienteDb, usuarioClienteUnifiedReqDTO)) {
				InfoClienteReqDTO upd = infoClienteConverter.mappingUsuarioClienteUnifiedReqDTOtoInfoClienteReqDTO(
						clienteDb, usuarioClienteUnifiedReqDTO);
				clienteRes = infoClienteHandler.updateInfoCliente(upd);
			}
			return infoUsuarioConverter.toUsuarioClienteUnifiedRes(usuarioRes, clienteRes.getIdCliente(),
					clienteRes.getContrasena());
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-person-repository", e);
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
	public Boolean deleteInfoUsuario(ObjectIdDTO requestDTO) throws GenericException {
		log.info("Metodo repository deleteInfoUsuario iniciado");
		Boolean response = false;
		try {
			InfoUsuario request = infoUsuarioValidators.validarEntidadInfoUsuario(requestDTO);
			request.setEstado(EnumStatus.DELETE.toString());
			request.setFechaModificacion(new Date());
			infoUsuarioDAO.saveAndFlush(request);
			infoClienteHandler.deleteInfoClienteByUsuarioId(requestDTO);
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
	public List<InfoUsuarioResDTO> listByInfoUsuario(InfoUsuarioReqDTO requestDto) throws GenericException {
		log.info("Metodo repository listByInfoUsuario iniciado");
		List<InfoUsuarioResDTO> response = new ArrayList<>();
		List<InfoUsuario> responseEntity;
		try {
			infoUsuarioValidators.validarInfoUsuario(requestDto);

			ExampleMatcher ignoringExampleMatcher = ExampleMatcher.matching()
					.withStringMatcher(StringMatcher.CONTAINING).withIgnoreCase();

			Example<InfoUsuario> listFiltros = Example.of(
					infoUsuarioConverter.mappingInfoUsuarioReqDTOtoInfoUsuarioEntity(requestDto),
					ignoringExampleMatcher);
			responseEntity = infoUsuarioDAO.findAll(listFiltros, Sort.by(Direction.ASC, InfoUsuario.IDUSUARIOVALUE));
			response = responseEntity.stream()
					.map(item -> infoUsuarioConverter.mappingInfoUsuarioEntitytoInfoUsuarioResDTO(item))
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
	public Page<InfoUsuarioResDTO> pageListByInfoUsuario(PageDTO<InfoUsuarioReqDTO> requestDto)
			throws GenericException {
		log.info("Metodo repository pageListByInfoUsuario iniciado");
		Page<InfoUsuarioResDTO> response;
		Pageable pageable;
		try {
			resourceValidators.validarPagina(requestDto);

			ExampleMatcher ignoringExampleMatcher = ExampleMatcher.matching()
					.withStringMatcher(StringMatcher.CONTAINING).withIgnoreCase();

			Example<InfoUsuario> example = Example.of(
					infoUsuarioConverter.mappingInfoUsuarioReqDTOtoInfoUsuarioEntity(requestDto.getTabla()),
					ignoringExampleMatcher);

			if ((requestDto.getOrder() != null) && (requestDto.getOrderValue() != null)) {
				pageable = PageRequest.of(requestDto.getPage(), requestDto.getSize(),
						Sort.by(Sort.Direction.valueOf(requestDto.getOrder()), requestDto.getOrderValue()));
			} else {
				pageable = PageRequest.of(requestDto.getPage(), requestDto.getSize(), Direction.ASC,
						InfoUsuario.IDUSUARIOVALUE);
			}

			Page<InfoUsuario> responsePageEntity = infoUsuarioDAO.findAll(example, pageable);
			response = responsePageEntity.map(infoUsuarioConverter::mappingInfoUsuarioEntitytoInfoUsuarioResDTO);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-person-repository", e);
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
	public UsuarioClienteUnifiedResDTO retrieveInfoUsuario(ObjectIdDTO request) throws GenericException {
		log.info("Metodo repository retrieveInfoUsuario iniciado");
		try {
			InfoUsuario entity = infoUsuarioValidators.validarEntidadInfoUsuario(request);
			InfoUsuarioResDTO usuarioRes = infoUsuarioConverter.mappingInfoUsuarioEntitytoInfoUsuarioResDTO(entity);
			return infoUsuarioConverter.toUsuarioClienteUnifiedRes(usuarioRes, null, null);
		} catch (GenericException e) {
			ExceptionLogSupport.logWarn("db-person-repository", e);
			throw e;
		}
	}
}
