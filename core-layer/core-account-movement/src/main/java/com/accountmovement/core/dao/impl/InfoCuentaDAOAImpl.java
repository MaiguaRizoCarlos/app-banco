package com.accountmovement.core.dao.impl;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.accountmovement.repository.postgres.handler.IInfoCuentaHandler;

import com.accountmovement.core.dao.IInfoCuentaDAO;
import com.personclientaccountmovement.dto.InfoCuentaReqDTO;
import com.personclientaccountmovement.dto.InfoCuentaResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* DAO Impl InfoCuenta
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class InfoCuentaDAOAImpl implements IInfoCuentaDAO {

	Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private IInfoCuentaHandler iInfoCuentaHandler;

	/**
	 * Método que guarda un InfoCuenta
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public InfoCuentaResDTO saveInfoCuenta(
			InfoCuentaReqDTO requestDTO) throws GenericException {
		return iInfoCuentaHandler.saveInfoCuenta(requestDTO);
	}

	/**
	 * Método que actualiza un InfoCuenta
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public InfoCuentaResDTO updateInfoCuenta(
			InfoCuentaReqDTO requestDTO) throws GenericException {
		return iInfoCuentaHandler.updateInfoCuenta(requestDTO);
	}

	/**
	 * Método que elimina un InfoCuenta
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Boolean deleteInfoCuenta(ObjectIdDTO requestDTO) throws GenericException {
		return iInfoCuentaHandler.deleteInfoCuenta(requestDTO);
	}

	/**
	 * Método que retorna la lista de InfoCuentas con filtros
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public List<InfoCuentaResDTO> listByInfoCuenta(
			InfoCuentaReqDTO requestDto) throws GenericException {
		return iInfoCuentaHandler.listByInfoCuenta(requestDto);
	}

	/**
	 * Método que retorna la paginación de una lista de InfoCuentas
	 * con filtros
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Page<InfoCuentaResDTO> pageListByInfoCuenta(
			PageDTO<InfoCuentaReqDTO> requestDto) throws GenericException {
		return iInfoCuentaHandler.pageListByInfoCuenta(requestDto);
	}
	
	/**
	 * Valida reglas de negocio para la operación solicitada.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Boolean validarInfoCuentaByUsuario(ObjectIdDTO request) throws GenericException {
		return iInfoCuentaHandler.validarInfoCuentaByUsuario(request);
	}
}
