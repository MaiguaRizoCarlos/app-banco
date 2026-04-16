package com.personclientaccountmovement.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
* DTO INFO_USUARIO_REQ
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InfoUsuarioReqDTO {

    private Long idUsuario;
    private String nombre;
    private String apellido;
    private String genero;
    private Integer edad;
    private String cedula;
    private String direccion;
    private String telefono;
    private String estado;
    private String usuarioRequest;
    private Date fechaCreacion;
    private String usuarioCreacion;
    private Date fechaModificacion;
    private String usuarioModificacion;
}