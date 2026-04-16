package com.personclient.repository.postgres.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.personclient.repository.postgres.entity.InfoUsuario;

/**
* Repositorio INFO_USUARIO
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Repository
public interface InfoUsuarioDAO extends JpaRepository<InfoUsuario, Long> {
    List<InfoUsuario> findByIdUsuarioAndEstado (Long idUsuario, String estado);
    List<InfoUsuario> findByCedulaAndEstado(String cedula, String estado);
    List<InfoUsuario> findByNombreAndApellidoAndEstado(String nombre, String apellido,String estado);
}
