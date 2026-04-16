package com.personclientaccountmovement.comp.bo;

import com.personclientaccountmovement.exception.GenericException;

/**
* Contrato de negocio compuesto PersonClient.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
public interface IPersonClientBO {

	// InfoUsuario
	public <T, R> R saveInfoUsuario(T data) throws GenericException;

	public <T, R> R updateInfoUsuario(T data) throws GenericException;

	public <T, R> R deleteInfoUsuario(T data) throws GenericException;

	public <T, R> R listByInfoUsuario(T data) throws GenericException;

	public <T, R> R pageListByInfoUsuario(T data) throws GenericException;

	// InfoCliente
	public <T, R> R saveInfoCliente(T data) throws GenericException;

	public <T, R> R updateInfoCliente(T data) throws GenericException;

	public <T, R> R deleteInfoCliente(T data) throws GenericException;

	public <T, R> R retrieveInfoCliente(T data) throws GenericException;

	public <T, R> R listByInfoCliente(T data) throws GenericException;

	public <T, R> R pageListByInfoCliente(T data) throws GenericException;

}
