package com.accountmovement.repository.postgres.entity;

import java.util.Date;
import java.math.BigDecimal;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import jakarta.persistence.*;
import lombok.Data;

import com.fasterxml.jackson.annotation.JsonFormat;

import com.accountmovement.repository.postgres.utils.MsCuentasConstants;


/**
* Entidad INFO_CUENTA
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Data
@Entity
@Table(name = "INFO_CUENTA", schema = MsCuentasConstants.SCHEMA_MS_CUENTAS)
public class InfoCuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cuenta")
    @SequenceGenerator(sequenceName = MsCuentasConstants.SCHEMA_MS_CUENTAS +
            ".seq_cuenta", allocationSize = 1, initialValue = 1, name = "seq_cuenta")
    @Column(name = "id_cuenta")
    private Long idCuenta;

    @Column(name = "numero_cuenta", unique = true)
    private String numeroCuenta;

    @Column(name = "tipo_cuenta_id")
    private Long tipoCuentaId;

    @Column(name = "usuario_id")
    private Long usuarioId;

    @Column(name = "saldo_inicial", precision = 15, scale = 2)
    private BigDecimal saldoInicial;

    @Column(name = "saldo_actual", precision = 15, scale = 2)
    private BigDecimal saldoActual;

    @Column(name = "estado")
    private String estado;

    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = MsCuentasConstants.TIMEZONE_DATE)
    @Column(name = "fecha_creacion")
    private Date fechaCreacion;

    @Column(name = "usuario_creacion")
    private String usuarioCreacion;

    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = MsCuentasConstants.TIMEZONE_DATE)
    @Column(name = "fecha_modificacion")
    private Date fechaModificacion;

    @Column(name = "usuario_modificacion")
    private String usuarioModificacion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "tipo_cuenta_id", insertable = false, updatable = false)
    private AdmiTipoCuenta admiTipoCuenta;

    public static final String IDCUENTAVALUE = "idCuenta";
}