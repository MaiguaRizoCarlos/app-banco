package com.accountmovement.core.support;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.accountmovement.core.bo.IPersonClientMessageProducer;
import com.personclientaccountmovement.dto.InfoCuentaResDTO;
import com.personclientaccountmovement.dto.InfoCuentaUsuarioUnifiedResDTO;
import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* Enriquecimiento de cuenta con datos de usuario.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class InfoCuentaUsuarioEnrichmentService {

	Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private IPersonClientMessageProducer personClientMessageProducer;

	/**
	 * Comprueba vía core-person-client que el titular existe (evita violación de FK al persistir en INFO_CUENTA).
	 */
	public void requireUsuarioExistsForCuenta(Long usuarioId) throws GenericException {
		log.info("Metodo core requireUsuarioExistsForCuenta iniciado");
		if (usuarioId == null || usuarioId == 0) {
			throw new GenericException("usuarioId es obligatorio para la cuenta",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		personClientMessageProducer.retrieveInfoUsuario(ObjectIdDTO.builder().objectId(usuarioId).build());
	}

	public InfoCuentaUsuarioUnifiedResDTO toUnified(InfoCuentaResDTO res, String userRequestHint) throws GenericException {
		log.info("Metodo core toUnified iniciado");
		Map<Long, UsuarioClienteUnifiedResDTO> cache = new HashMap<>();
		return buildUnified(res, userRequestHint, cache);
	}

	public List<InfoCuentaUsuarioUnifiedResDTO> toUnifiedList(List<InfoCuentaResDTO> list, String userRequestHint)
			throws GenericException {
				log.info("Metodo core toUnifiedList iniciado");
		Map<Long, UsuarioClienteUnifiedResDTO> cache = new HashMap<>();
		List<InfoCuentaUsuarioUnifiedResDTO> out = new ArrayList<>();
		for (InfoCuentaResDTO r : list) {
			out.add(buildUnified(r, userRequestHint, cache));
		}
		return out;
	}

	public Page<InfoCuentaUsuarioUnifiedResDTO> toUnifiedPage(Page<InfoCuentaResDTO> page, String userRequestHint)
			throws GenericException {
				log.info("Metodo core toUnifiedPage iniciado");
		Map<Long, UsuarioClienteUnifiedResDTO> cache = new HashMap<>();
		List<InfoCuentaUsuarioUnifiedResDTO> content = new ArrayList<>();
		for (InfoCuentaResDTO r : page.getContent()) {
			content.add(buildUnified(r, userRequestHint, cache));
		}
		return new PageImpl<>(content, page.getPageable(), page.getTotalElements());
	}

	private InfoCuentaUsuarioUnifiedResDTO buildUnified(InfoCuentaResDTO res, String userRequestHint,
			Map<Long, UsuarioClienteUnifiedResDTO> cache) throws GenericException {
				log.info("Metodo core buildUnified iniciado");
		String nombre = null;
		String apellido = null;
		if (res.getUsuarioId() != null) {
			UsuarioClienteUnifiedResDTO u = cache.computeIfAbsent(res.getUsuarioId(), this::safeRetrieveUsuario);
			if (u != null) {
				nombre = u.getNombre();
				apellido = u.getApellido();
			}
		}
		String usuarioReq = userRequestHint;
		if (usuarioReq == null || usuarioReq.isBlank()) {
			if (res.getUsuarioModificacion() != null && !res.getUsuarioModificacion().isBlank()) {
				usuarioReq = res.getUsuarioModificacion();
			} else if (res.getUsuarioCreacion() != null && !res.getUsuarioCreacion().isBlank()) {
				usuarioReq = res.getUsuarioCreacion();
			}
		}
		return InfoCuentaUsuarioUnifiedResDTO.builder()
				.idCuenta(res.getIdCuenta())
				.tipoCuentaId(res.getTipoCuentaId())
				.numeroCuenta(res.getNumeroCuenta())
				.nombreTipoCuenta(res.getTipoCuentaNombre())
				.usuarioId(res.getUsuarioId())
				.nombre(nombre)
				.apellido(apellido)
				.saldoInicial(res.getSaldoInicial())
				.saldoActual(res.getSaldoActual())
				.estado(res.getEstado())
				.usuarioRequest(usuarioReq)
				.build();
	}

	private UsuarioClienteUnifiedResDTO safeRetrieveUsuario(Long usuarioId) {
		log.info("Metodo core safeRetrieveUsuario iniciado");
		try {
			return personClientMessageProducer.retrieveInfoUsuario(ObjectIdDTO.builder().objectId(usuarioId).build());
		} catch (GenericException e) {
			return null;
		}
	}
}
