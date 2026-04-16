package com.personclient.repository.postgres.utils;

import java.util.Date;
import java.util.Objects;

import org.springframework.stereotype.Service;

import com.personclient.repository.postgres.entity.InfoUsuario;
import com.personclientaccountmovement.dto.InfoUsuarioReqDTO;
import com.personclientaccountmovement.dto.InfoUsuarioResDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedReqDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.enums.EnumStatus;

/**
* Conversión entre entidad InfoUsuario y DTOs.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class InfoUsuarioConverter {

        public InfoUsuario mappingInfoUsuarioReqDTOtoInfoUsuarioEntity(
                        InfoUsuarioReqDTO requestDTO) {
                InfoUsuario infoUsuario = new InfoUsuario();
                infoUsuario.setIdUsuario((requestDTO.getIdUsuario() != null
                                && requestDTO.getIdUsuario() != 0)
                                                ? requestDTO.getIdUsuario()
                                                : null);
                infoUsuario.setEdad((requestDTO.getEdad() != null
                                && requestDTO.getEdad() != 0)
                                                ? requestDTO.getEdad()
                                                : null);

                infoUsuario.setApellido((requestDTO.getApellido() == null || requestDTO.getApellido().isEmpty()
                                || requestDTO.getApellido().trim().isEmpty()) ? null : requestDTO.getApellido());
                infoUsuario.setDireccion((requestDTO.getDireccion() == null || requestDTO.getDireccion().isEmpty()
                                || requestDTO.getDireccion().trim().isEmpty()) ? null : requestDTO.getDireccion());
                infoUsuario.setGenero((requestDTO.getGenero() == null || requestDTO.getGenero().isEmpty()
                                || requestDTO.getGenero().trim().isEmpty()) ? null : requestDTO.getGenero());
                infoUsuario.setCedula((requestDTO.getCedula() == null || requestDTO.getCedula().isEmpty()
                                || requestDTO.getCedula().trim().isEmpty()) ? null : requestDTO.getCedula());
                infoUsuario.setNombre((requestDTO.getNombre() == null || requestDTO.getNombre().isEmpty()
                                || requestDTO.getNombre().trim().isEmpty()) ? null : requestDTO.getNombre());
                infoUsuario.setTelefono((requestDTO.getTelefono() == null || requestDTO.getTelefono().isEmpty()
                                || requestDTO.getTelefono().trim().isEmpty()) ? null : requestDTO.getTelefono());

                            
                infoUsuario.setEstado((requestDTO.getEstado() == null || requestDTO.getEstado().isEmpty()
                                || requestDTO.getEstado().trim().isEmpty()) ?  EnumStatus.ACTIVE.toString(): 
                                requestDTO.getEstado());

                infoUsuario.setUsuarioCreacion(
                                (requestDTO.getUsuarioCreacion() == null || requestDTO.getUsuarioCreacion().isEmpty()
                                                || requestDTO.getUsuarioCreacion().trim().isEmpty()) ? null
                                                                : requestDTO.getUsuarioCreacion());
                                                                
                infoUsuario.setFechaCreacion(requestDTO.getFechaCreacion());

                infoUsuario.setUsuarioModificacion(
                                (requestDTO.getUsuarioModificacion() == null || requestDTO.getUsuarioModificacion().isEmpty()
                                                || requestDTO.getUsuarioModificacion().trim().isEmpty()) ? null
                                                                : requestDTO.getUsuarioModificacion());

                infoUsuario.setFechaModificacion(requestDTO.getFechaModificacion());

                return infoUsuario;
        }

        public InfoUsuarioReqDTO mappingInfoUsuarioEntitytoInfoUsuarioReqDTO(
                        InfoUsuario response) {
                InfoUsuarioReqDTO infoUsuarioDTO = new InfoUsuarioReqDTO();
                infoUsuarioDTO
                                .setIdUsuario((response.getIdUsuario() != null
                                                && response.getIdUsuario() != 0) ? response.getIdUsuario()
                                                                : null);

                infoUsuarioDTO.setApellido(response.getApellido());
                infoUsuarioDTO.setDireccion(response.getDireccion());
                infoUsuarioDTO.setEdad(response.getEdad());
                infoUsuarioDTO.setGenero(response.getGenero());
                infoUsuarioDTO.setCedula(response.getCedula());
                infoUsuarioDTO.setNombre(response.getNombre());
                infoUsuarioDTO.setTelefono(response.getTelefono());

                infoUsuarioDTO.setEstado(response.getEstado());
                infoUsuarioDTO.setUsuarioCreacion(response.getUsuarioCreacion());
                infoUsuarioDTO.setFechaCreacion(response.getFechaCreacion());
                infoUsuarioDTO.setUsuarioModificacion(response.getUsuarioModificacion());
                infoUsuarioDTO.setFechaModificacion(response.getFechaModificacion());
                return infoUsuarioDTO;
        }

        public InfoUsuarioResDTO mappingInfoUsuarioEntitytoInfoUsuarioResDTO(
                        InfoUsuario response) {
                InfoUsuarioResDTO infoUsuarioDTO = new InfoUsuarioResDTO();
                infoUsuarioDTO
                                .setIdUsuario((response.getIdUsuario() != null
                                                && response.getIdUsuario() != 0) ? response.getIdUsuario()
                                                                : null);

                infoUsuarioDTO.setApellido(response.getApellido());
                infoUsuarioDTO.setDireccion(response.getDireccion());
                infoUsuarioDTO.setEdad(response.getEdad());
                infoUsuarioDTO.setGenero(response.getGenero());
                infoUsuarioDTO.setCedula(response.getCedula());
                infoUsuarioDTO.setNombre(response.getNombre());
                infoUsuarioDTO.setTelefono(response.getTelefono());

                infoUsuarioDTO.setEstado(response.getEstado());
                infoUsuarioDTO.setUsuarioCreacion(response.getUsuarioCreacion());
                infoUsuarioDTO.setFechaCreacion(response.getFechaCreacion());
                infoUsuarioDTO.setUsuarioModificacion(response.getUsuarioModificacion());
                infoUsuarioDTO.setFechaModificacion(response.getFechaModificacion());
                return infoUsuarioDTO;
        }


        public InfoUsuarioReqDTO toInfoUsuarioReqForUnifiedAlta(UsuarioClienteUnifiedReqDTO unified) {
                String actor = unified.getUserRequest() != null && !unified.getUserRequest().isBlank()
                                ? unified.getUserRequest()
                                : null;
                InfoUsuarioReqDTO usuarioReq = InfoUsuarioReqDTO.builder()
                                .nombre(unified.getNombre())
                                .apellido(unified.getApellido())
                                .genero(unified.getGenero())
                                .edad(unified.getEdad())
                                .cedula(unified.getCedula())
                                .direccion(unified.getDireccion())
                                .telefono(unified.getTelefono())
                                .build();
                return usuarioReq;
        }

/**
* Actualización unificada: mezcla payload plano sobre el usuario ya persistido.
*/
        public InfoUsuarioReqDTO toInfoUsuarioReqForUnifiedUpdate(InfoUsuarioResDTO db,
                        UsuarioClienteUnifiedReqDTO in) {
                String estado = in.getEstado() != null && !in.getEstado().isBlank() ? in.getEstado() : db.getEstado();
                return InfoUsuarioReqDTO.builder()
                                .idUsuario(db.getIdUsuario())
                                .nombre(Objects.requireNonNullElse(in.getNombre(), db.getNombre()))
                                .apellido(Objects.requireNonNullElse(in.getApellido(), db.getApellido()))
                                .genero(Objects.requireNonNullElse(in.getGenero(), db.getGenero()))
                                .edad(Objects.requireNonNullElse(in.getEdad(), db.getEdad()))
                                .cedula(Objects.requireNonNullElse(in.getCedula(), db.getCedula()))
                                .direccion(Objects.requireNonNullElse(in.getDireccion(), db.getDireccion()))
                                .telefono(Objects.requireNonNullElse(in.getTelefono(), db.getTelefono()))
                                .estado(estado)
                                .fechaCreacion(db.getFechaCreacion())
                                .usuarioCreacion(db.getUsuarioCreacion())
                                .fechaModificacion(new Date())
                                .usuarioModificacion(in.getUserRequest())
                                .build();
        }

       
        public UsuarioClienteUnifiedResDTO toUsuarioClienteUnifiedRes(InfoUsuarioResDTO usuarioRes, Long idCliente,
                        String contrasena) {
                return UsuarioClienteUnifiedResDTO.builder()
                                .idUsuario(usuarioRes.getIdUsuario())
                                .idCliente(idCliente)
                                .nombre(usuarioRes.getNombre())
                                .apellido(usuarioRes.getApellido())
                                .genero(usuarioRes.getGenero())
                                .edad(usuarioRes.getEdad())
                                .cedula(usuarioRes.getCedula())
                                .direccion(usuarioRes.getDireccion())
                                .telefono(usuarioRes.getTelefono())
                                .estado(usuarioRes.getEstado())
                                .contrasena(contrasena)
                                .build();
        }

        
}
