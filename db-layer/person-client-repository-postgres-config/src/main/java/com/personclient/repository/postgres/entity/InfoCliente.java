package com.personclient.repository.postgres.entity;

import java.util.Date;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.personclient.repository.postgres.utils.MsClientesConstants;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

/**
* Entidad JPA de cliente.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Data
@Entity
@Table(name = "INFO_CLIENTE", schema = MsClientesConstants.SCHEMA_MS_CLIENTES)
public class InfoCliente {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cliente")
	@SequenceGenerator(sequenceName = MsClientesConstants.SCHEMA_MS_CLIENTES + ".seq_cliente", allocationSize = 1,
			initialValue = 1, name = "seq_cliente")
	@Column(name = "id_cliente")
	private Long idCliente;

	@Column(name = "usuario_id")
	private Long usuarioId;

	@Column(name = "contrasena")
	private String contrasena;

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

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "usuario_id", insertable = false, updatable = false)
	private InfoUsuario infoUsuario;

	public static final String IDCLIENTEVALUE = "idCliente";
}
