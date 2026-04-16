package com.personclientaccountmovement.comp.communication.support;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.dto.InfoClienteResDTO;
import com.personclientaccountmovement.dto.InfoCuentaResDTO;
import com.personclientaccountmovement.dto.InfoCuentaUsuarioUnifiedResDTO;
import com.personclientaccountmovement.dto.InfoMovimientoResDTO;
import com.personclientaccountmovement.dto.InfoUsuarioResDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* Conversión de payloads entre gRPC y modelos internos.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Component
public class GrpcPayloadConverter {

	private final ObjectMapper objectMapper;

	public GrpcPayloadConverter(ObjectMapper objectMapper) {
		this.objectMapper = objectMapper;
	}

	public InfoUsuarioResDTO toInfoUsuarioRes(Object raw) throws GenericException {
		return convert(raw, InfoUsuarioResDTO.class, "usuario");
	}

	public InfoClienteResDTO toInfoClienteRes(Object raw) throws GenericException {
		return convert(raw, InfoClienteResDTO.class, "cliente");
	}

	public InfoClienteResDTO firstClienteFromList(Object raw) throws GenericException {
		if (!(raw instanceof List<?> lista) || lista.isEmpty()) {
			throw new GenericException("Cliente no encontrado", PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		return toInfoClienteRes(lista.get(0));
	}

	public List<InfoClienteResDTO> toClienteResList(Object raw) throws GenericException {
		if (!(raw instanceof List<?> lista)) {
			throw new GenericException("Se esperaba lista de clientes", PersonClientAccountMovementConfigConstants.CODE_ERROR_GENERIC);
		}
		List<InfoClienteResDTO> out = new ArrayList<>();
		for (Object o : lista) {
			out.add(toInfoClienteRes(o));
		}
		return out;
	}

	public InfoCuentaResDTO toInfoCuentaRes(Object raw) throws GenericException {
		InfoCuentaUsuarioUnifiedResDTO u = convert(raw, InfoCuentaUsuarioUnifiedResDTO.class, "cuenta");
		InfoCuentaResDTO r = new InfoCuentaResDTO();
		r.setIdCuenta(u.getIdCuenta());
		r.setNumeroCuenta(u.getNumeroCuenta());
		r.setTipoCuentaId(u.getTipoCuentaId());
		r.setTipoCuentaNombre(u.getNombreTipoCuenta());
		r.setUsuarioId(u.getUsuarioId());
		r.setSaldoInicial(u.getSaldoInicial());
		r.setSaldoActual(u.getSaldoActual());
		r.setEstado(u.getEstado());
		return r;
	}

	public InfoMovimientoResDTO toInfoMovimientoRes(Object raw) throws GenericException {
		return convert(raw, InfoMovimientoResDTO.class, "movimiento");
	}

	private <T> T convert(Object raw, Class<T> type, String label) throws GenericException {
		if (raw == null) {
			throw new GenericException("Respuesta vacía al procesar " + label,
					PersonClientAccountMovementConfigConstants.CODE_ERROR_GENERIC);
		}
		if (type.isInstance(raw)) {
			return type.cast(raw);
		}
		if (raw instanceof Map<?, ?>) {
			try {
				return objectMapper.convertValue(raw, type);
			} catch (IllegalArgumentException e) {
				throw new GenericException("No se pudo mapear respuesta de " + label + ": " + e.getMessage(),
						PersonClientAccountMovementConfigConstants.CODE_ERROR_GENERIC);
			}
		}
		throw new GenericException("Tipo de respuesta inesperado para " + label + ": " + raw.getClass().getName(),
				PersonClientAccountMovementConfigConstants.CODE_ERROR_GENERIC);
	}
}
