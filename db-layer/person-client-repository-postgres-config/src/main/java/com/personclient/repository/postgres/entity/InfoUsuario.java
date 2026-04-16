package com.personclient.repository.postgres.entity;

import java.util.Date;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import jakarta.persistence.*;
import lombok.Data;

import com.fasterxml.jackson.annotation.JsonFormat;

import com.personclient.repository.postgres.utils.MsClientesConstants;

/**
* Entidad INFO_USUARIO
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Data
@Entity
@Table(name = "INFO_USUARIO", schema = MsClientesConstants.SCHEMA_MS_CLIENTES)
public class InfoUsuario {
 
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_usuario")
    @SequenceGenerator(sequenceName = MsClientesConstants.SCHEMA_MS_CLIENTES +
            ".seq_usuario", allocationSize = 1, initialValue = 1, name = "seq_usuario")
    @Column(name = "id_usuario")
    private Long idUsuario;
 
    @Column(name = "nombre")
    private String nombre;
 
    @Column(name = "apellido")
    private String apellido;
 
    @Column(name = "genero")
    private String genero;
 
    @Column(name = "edad")
    private Integer edad;
 
    @Column(name = "cedula", unique = true, length = 10)
    private String cedula;
 
    @Column(name = "direccion")
    private String direccion;
 
    @Column(name = "telefono")
    private String telefono;
 
    @Column(name = "estado")
    private String estado;
 
    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = MsClientesConstants.TIMEZONE_DATE)
    @Column(name = "fecha_creacion")
    private Date fechaCreacion;
 
    @Column(name = "usuario_creacion")
    private String usuarioCreacion;
 
    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = MsClientesConstants.TIMEZONE_DATE)
    @Column(name = "fecha_modificacion")
    private Date fechaModificacion;
 
    @Column(name = "usuario_modificacion")
    private String usuarioModificacion;
 
    public static final String IDUSUARIOVALUE = "idUsuario";
}