package com.personclient.repository.postgres.utils;

import java.util.Date;

import org.springframework.stereotype.Service;

import com.personclient.repository.postgres.entity.InfoCliente;
import com.personclient.repository.postgres.entity.InfoUsuario;
import com.personclientaccountmovement.dto.InfoClienteReqDTO;
import com.personclientaccountmovement.dto.InfoClienteResDTO;
import com.personclientaccountmovement.dto.InfoUsuarioResDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedReqDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.enums.EnumStatus;

/**
* Conversión entre entidad InfoCliente y DTOs.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class InfoClienteConverter {

	public InfoCliente mappingInfoClienteReqDTOtoInfoClienteEntity(InfoClienteReqDTO requestDTO) {
		InfoCliente infoCliente = new InfoCliente();
		infoCliente.setIdCliente(
				(requestDTO.getIdCliente() != null && requestDTO.getIdCliente() != 0) ? requestDTO.getIdCliente()
						: null);
		infoCliente.setUsuarioId(
				(requestDTO.getUsuarioId() != null && requestDTO.getUsuarioId() != 0) ? requestDTO.getUsuarioId()
						: null);

		infoCliente.setContrasena((requestDTO.getContrasena() == null || requestDTO.getContrasena().isEmpty()
				|| requestDTO.getContrasena().trim().isEmpty()) ? null : requestDTO.getContrasena());

		infoCliente.setEstado((requestDTO.getEstado() == null || requestDTO.getEstado().isEmpty()
				|| requestDTO.getEstado().trim().isEmpty()) ? EnumStatus.ACTIVE.toString() : requestDTO.getEstado());

		infoCliente.setUsuarioCreacion(
				(requestDTO.getUsuarioCreacion() == null || requestDTO.getUsuarioCreacion().isEmpty()
						|| requestDTO.getUsuarioCreacion().trim().isEmpty()) ? null : requestDTO.getUsuarioCreacion());

		infoCliente.setFechaCreacion(requestDTO.getFechaCreacion());

		infoCliente.setUsuarioModificacion(
				(requestDTO.getUsuarioModificacion() == null || requestDTO.getUsuarioModificacion().isEmpty()
						|| requestDTO.getUsuarioModificacion().trim().isEmpty()) ? null
						: requestDTO.getUsuarioModificacion());

		infoCliente.setFechaModificacion(requestDTO.getFechaModificacion());

		return infoCliente;
	}


	public InfoCliente mappingUsuarioClienteUnifiedReqDTOtoInfoClienteEntity(UsuarioClienteUnifiedReqDTO requestDTO) {
		InfoCliente infoCliente = new InfoCliente();
		InfoUsuario infoUsuario = new InfoUsuario();

        infoUsuario.setNombre((requestDTO.getNombre() == null || requestDTO.getNombre().isEmpty()
				|| requestDTO.getNombre().trim().isEmpty()) ? null : requestDTO.getNombre());

        infoUsuario.setApellido((requestDTO.getApellido() == null || requestDTO.getApellido().isEmpty()
				|| requestDTO.getApellido().trim().isEmpty()) ? null : requestDTO.getApellido());

        infoUsuario.setCedula((requestDTO.getCedula() == null || requestDTO.getCedula().isEmpty()
				|| requestDTO.getCedula().trim().isEmpty()) ? null : requestDTO.getCedula());
	
        infoUsuario.setDireccion((requestDTO.getDireccion() == null || requestDTO.getDireccion().isEmpty()
				|| requestDTO.getDireccion().trim().isEmpty()) ? null : requestDTO.getDireccion());

        infoUsuario.setTelefono((requestDTO.getTelefono() == null || requestDTO.getTelefono().isEmpty()
				|| requestDTO.getTelefono().trim().isEmpty()) ? null : requestDTO.getTelefono());

        infoUsuario.setEstado((requestDTO.getEstado() == null || requestDTO.getEstado().isEmpty()
				|| requestDTO.getEstado().trim().isEmpty()) ? EnumStatus.ACTIVE.toString() : requestDTO.getEstado());

		infoCliente.setEstado((requestDTO.getEstado() == null || requestDTO.getEstado().isEmpty()
				|| requestDTO.getEstado().trim().isEmpty()) ? EnumStatus.ACTIVE.toString() : requestDTO.getEstado());

        infoCliente.setInfoUsuario(infoUsuario);

		return infoCliente;
	}

	public InfoClienteReqDTO mappingInfoClienteEntitytoInfoClienteReqDTO(InfoCliente response) {
		InfoClienteReqDTO infoClienteDTO = new InfoClienteReqDTO();
		infoClienteDTO.setIdCliente(
				(response.getIdCliente() != null && response.getIdCliente() != 0) ? response.getIdCliente() : null);

		infoClienteDTO.setUsuarioId(response.getUsuarioId());
		infoClienteDTO.setContrasena(response.getContrasena());

		infoClienteDTO.setEstado(response.getEstado());
		infoClienteDTO.setUsuarioCreacion(response.getUsuarioCreacion());
		infoClienteDTO.setFechaCreacion(response.getFechaCreacion());
		infoClienteDTO.setUsuarioModificacion(response.getUsuarioModificacion());
		infoClienteDTO.setFechaModificacion(response.getFechaModificacion());
		return infoClienteDTO;
	}

	public InfoClienteResDTO mappingInfoClienteEntitytoInfoClienteResDTO(InfoCliente response) {
		InfoClienteResDTO infoClienteDTO = new InfoClienteResDTO();
		infoClienteDTO.setIdCliente(
				(response.getIdCliente() != null && response.getIdCliente() != 0) ? response.getIdCliente() : null);

		infoClienteDTO.setUsuarioId(response.getUsuarioId());
		infoClienteDTO.setContrasena(response.getContrasena());

		infoClienteDTO.setEstado(response.getEstado());
		infoClienteDTO.setUsuarioCreacion(response.getUsuarioCreacion());
		infoClienteDTO.setFechaCreacion(response.getFechaCreacion());
		infoClienteDTO.setUsuarioModificacion(response.getUsuarioModificacion());
		infoClienteDTO.setFechaModificacion(response.getFechaModificacion());
		return infoClienteDTO;
	}

	public UsuarioClienteUnifiedResDTO mappingInfoClienteEntitytoUsuarioClienteUnifiedResDTO(InfoCliente response) {
		return UsuarioClienteUnifiedResDTO.builder()
                                .idUsuario(response.getInfoUsuario().getIdUsuario())
                                .idCliente(response.getIdCliente())
                                .nombre(response.getInfoUsuario().getNombre())
                                .apellido(response.getInfoUsuario().getApellido())
                                .genero(response.getInfoUsuario().getGenero())
                                .edad(response.getInfoUsuario().getEdad())
                                .cedula(response.getInfoUsuario().getCedula())
                                .direccion(response.getInfoUsuario().getDireccion())
                                .telefono(response.getInfoUsuario().getTelefono())
                                .estado(response.getInfoUsuario().getEstado())
                                .contrasena(response.getContrasena())
                                .build();
	}


	public InfoClienteReqDTO mappingUsuarioClienteUnifiedReqDTOtoInfoClienteReqDTO(InfoUsuarioResDTO usuarioRes,
			UsuarioClienteUnifiedReqDTO unified) {
		return InfoClienteReqDTO.builder()
				.usuarioId(usuarioRes.getIdUsuario())
				.contrasena(unified.getContrasena())
				.estado(EnumStatus.ACTIVE.toString())
				.usuarioCreacion(unified.getUserRequest())
				.fechaCreacion(new Date())
				.build();
	}

	public InfoClienteReqDTO mappingUsuarioClienteUnifiedReqDTOtoInfoClienteReqDTO(InfoClienteResDTO clienteDb,
			UsuarioClienteUnifiedReqDTO unified) {
		return InfoClienteReqDTO.builder()
				.idCliente(clienteDb.getIdCliente())
				.usuarioId(clienteDb.getUsuarioId())
				.contrasena(unified.getContrasena())
				.estado(clienteDb.getEstado())
				.fechaCreacion(clienteDb.getFechaCreacion())
				.usuarioCreacion(clienteDb.getUsuarioCreacion())
				.fechaModificacion(new Date())
				.usuarioModificacion(unified.getUserRequest())
				.build();
	}

}
