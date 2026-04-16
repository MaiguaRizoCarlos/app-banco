package com.accountmovement.repository.postgres.dao;

import java.util.List;
import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.accountmovement.repository.postgres.entity.InfoMovimiento;

/**
* Repositorio INFO_MOVIMIENTO
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Repository
public interface InfoMovimientoDAO extends JpaRepository<InfoMovimiento, Long> {
    List<InfoMovimiento> findByCuentaId (Long idCuenta);
    List<InfoMovimiento> findByIdMovimiento (Long idMovimiento);
    List<InfoMovimiento> findByIdMovimientoAndCuentaId (Long idMovimiento, Long idCuenta);

    @Query(" SELECT r FROM InfoMovimiento r " +
        " WHERE r.cuentaId = :idCuenta " +
        " ORDER BY r.idMovimiento DESC " +
        " LIMIT 1 ")
    List<InfoMovimiento> findLastMovimientoByCuentaId(@Param("idCuenta") Long idCuenta);

    @Query(" SELECT r FROM InfoMovimiento r " +
        " join InfoCuenta c on c.idCuenta = r.cuentaId " +
        " WHERE c.usuarioId = :idUsuario  and r.fechaCreacion between :fechaDesde and :fechaHasta" +
        " and c.estado = 'ACTIVE' " +
        " ORDER BY c.numeroCuenta, r.fechaCreacion  DESC")
    List<InfoMovimiento> listByInfoMovimientoReporte(@Param("idUsuario") Long idUsuario, @Param("fechaDesde") Date fechaDesde, @Param("fechaHasta") Date fechaHasta);
}
