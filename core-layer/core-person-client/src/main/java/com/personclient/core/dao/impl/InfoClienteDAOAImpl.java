package com.personclient.core.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.personclient.core.dao.IInfoClienteDAO;
import com.personclient.repository.postgres.handler.IInfoClienteHandler;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedReqDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.dto.InfoClienteReqDTO;
import com.personclientaccountmovement.dto.InfoClienteResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* Adaptador de acceso a datos de InfoCliente hacia repositorio.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class InfoClienteDAOAImpl implements IInfoClienteDAO {

	@Autowired
	private IInfoClienteHandler iInfoClienteHandler;

	/**
	 * Persiste el registro indicado en la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public InfoClienteResDTO saveInfoCliente(InfoClienteReqDTO requestDTO) throws GenericException {
		return iInfoClienteHandler.saveInfoCliente(requestDTO);
	}

	/**
	 * Actualiza el registro indicado en la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public InfoClienteResDTO updateInfoCliente(InfoClienteReqDTO requestDTO) throws GenericException {
		return iInfoClienteHandler.updateInfoCliente(requestDTO);
	}

	/**
	 * Realiza baja lógica u operación de borrado según reglas de negocio.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Boolean deleteInfoCliente(ObjectIdDTO requestDTO) throws GenericException {
		return iInfoClienteHandler.deleteInfoCliente(requestDTO);
	}

	/**
	 * Operación retrieveInfoCliente.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public UsuarioClienteUnifiedResDTO retrieveInfoCliente(ObjectIdDTO requestDTO) throws GenericException {
		return iInfoClienteHandler.retrieveInfoCliente(requestDTO);
	}

	/**
	 * Consulta listados filtrados según criterios de la solicitud.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public List<UsuarioClienteUnifiedResDTO> listByInfoCliente(UsuarioClienteUnifiedReqDTO requestDto) throws GenericException {
		return iInfoClienteHandler.listByInfoCliente(requestDto);
	}

	/**
	 * Consulta paginada con filtros y orden aplicados.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public Page<UsuarioClienteUnifiedResDTO> pageListByInfoCliente(PageDTO<UsuarioClienteUnifiedReqDTO> requestDto)
			throws GenericException {
		return iInfoClienteHandler.pageListByInfoCliente(requestDto);
	}
}
