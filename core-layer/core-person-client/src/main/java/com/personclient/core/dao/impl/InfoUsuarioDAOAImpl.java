package com.personclient.core.dao.impl;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.personclient.repository.postgres.handler.IInfoUsuarioHandler;

import com.personclient.core.dao.IInfoUsuarioDAO;
import com.personclientaccountmovement.dto.InfoUsuarioReqDTO;
import com.personclientaccountmovement.dto.InfoUsuarioResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedReqDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* DAO Impl InfoUsuario
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class InfoUsuarioDAOAImpl implements IInfoUsuarioDAO {

	Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private IInfoUsuarioHandler iInfoUsuarioHandler;

	/**
	 * Método que guarda un InfoUsuario
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public UsuarioClienteUnifiedResDTO saveInfoUsuario(
			UsuarioClienteUnifiedReqDTO requestDTO) throws GenericException {
		return iInfoUsuarioHandler.saveInfoUsuario(requestDTO);
	}

	/**
	 * Método que actualiza un InfoUsuario
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public UsuarioClienteUnifiedResDTO updateInfoUsuario(
			UsuarioClienteUnifiedReqDTO requestDTO) throws GenericException {
		return iInfoUsuarioHandler.updateInfoUsuario(requestDTO);
	}

	/**
	 * Método que elimina un InfoUsuario
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Boolean deleteInfoUsuario(ObjectIdDTO requestDTO) throws GenericException {
		return iInfoUsuarioHandler.deleteInfoUsuario(requestDTO);
	}

	/**
	 * Método que retorna la lista de InfoUsuarios con filtros
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public List<InfoUsuarioResDTO> listByInfoUsuario(
			InfoUsuarioReqDTO requestDto) throws GenericException {
		return iInfoUsuarioHandler.listByInfoUsuario(requestDto);
	}

	/**
	 * Método que retorna la paginación de una lista de InfoUsuarios
	 * con filtros
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Page<InfoUsuarioResDTO> pageListByInfoUsuario(
			PageDTO<InfoUsuarioReqDTO> requestDto) throws GenericException {
		return iInfoUsuarioHandler.pageListByInfoUsuario(requestDto);
	}

	/**
	 * Operación retrieveInfoUsuario.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public UsuarioClienteUnifiedResDTO retrieveInfoUsuario(ObjectIdDTO requestDTO) throws GenericException {
		return iInfoUsuarioHandler.retrieveInfoUsuario(requestDTO);
	}
	
}
