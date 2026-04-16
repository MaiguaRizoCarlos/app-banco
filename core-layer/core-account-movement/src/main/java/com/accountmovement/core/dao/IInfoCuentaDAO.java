package com.accountmovement.core.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.personclientaccountmovement.dto.InfoCuentaReqDTO;
import com.personclientaccountmovement.dto.InfoCuentaResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* DAO InfoCuenta
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public interface IInfoCuentaDAO {
	public InfoCuentaResDTO saveInfoCuenta(
			InfoCuentaReqDTO request) throws GenericException;

	public InfoCuentaResDTO updateInfoCuenta(
			InfoCuentaReqDTO request) throws GenericException;

	public Boolean deleteInfoCuenta(ObjectIdDTO request) throws GenericException;

	public List<InfoCuentaResDTO> listByInfoCuenta(
			InfoCuentaReqDTO request) throws GenericException;

	public Page<InfoCuentaResDTO> pageListByInfoCuenta(
			PageDTO<InfoCuentaReqDTO> request) throws GenericException;

	public Boolean validarInfoCuentaByUsuario(ObjectIdDTO request) throws GenericException;
}
