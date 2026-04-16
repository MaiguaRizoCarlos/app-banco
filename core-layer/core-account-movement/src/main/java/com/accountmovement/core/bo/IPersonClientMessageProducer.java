package com.accountmovement.core.bo;

import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* Contrato del productor hacia el núcleo PersonClient: recuperación de usuario por id.
* El hint {@code userRequestHint} aporta trazabilidad (p. ej. usuario REST) en el envelope Kafka.
* El método por defecto delega sin hint.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
public interface IPersonClientMessageProducer {

	UsuarioClienteUnifiedResDTO retrieveInfoUsuario(ObjectIdDTO data, String userRequestHint) throws GenericException;

	default UsuarioClienteUnifiedResDTO retrieveInfoUsuario(ObjectIdDTO data) throws GenericException {
		return retrieveInfoUsuario(data, null);
	}
}
