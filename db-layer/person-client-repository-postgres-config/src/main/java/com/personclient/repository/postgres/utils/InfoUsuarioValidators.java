package com.personclient.repository.postgres.utils;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.dto.InfoUsuarioReqDTO;
import com.personclientaccountmovement.dto.InfoUsuarioResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedReqDTO;
import com.personclientaccountmovement.enums.EnumStatus;
import com.personclientaccountmovement.exception.GenericException;
import com.personclient.repository.postgres.dao.InfoUsuarioDAO;
import com.personclient.repository.postgres.entity.InfoUsuario;


/**
* Clase donde se encuentran las validaciones de los resources
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Component
public class InfoUsuarioValidators {

	@Autowired
	InfoUsuarioDAO infoUsuarioDAO;

	@Autowired
	InfoUsuarioConverter infoUsuarioConverter;

	/**
	 * Métodos para validar InfoUsuario
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	public void validarGuardarInfoUsuario(InfoUsuarioReqDTO request) throws GenericException {
		if (request.getCedula() != null && !request.getCedula().isBlank()) {
			List<InfoUsuario> duplicadosCedula = infoUsuarioDAO
					.findByCedulaAndEstado(request.getCedula(), EnumStatus.ACTIVE.toString());
			if (!duplicadosCedula.isEmpty()) {
				throw new GenericException("La cédula ya existe",
						PersonClientAccountMovementConfigConstants.MISSING_VALUES);
			}
		}

		if (request.getNombre() != null && request.getApellido() != null) {
			List<InfoUsuario> listInfoUsuarioDatos = infoUsuarioDAO.findByNombreAndApellidoAndEstado(
					request.getNombre(), request.getApellido(), EnumStatus.ACTIVE.toString());
			if (!listInfoUsuarioDatos.isEmpty()) {
				throw new GenericException("El nombre y apellido del usuario ya existe",
						PersonClientAccountMovementConfigConstants.MISSING_VALUES);
			}
		}

		if(request.getNombre() == null || request.getNombre().isBlank()) {
			throw new GenericException("El nombre es obligatorio",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getApellido() == null || request.getApellido().isBlank()) {
			throw new GenericException("El apellido es obligatorio",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getCedula() == null || request.getCedula().isBlank()) {
			throw new GenericException("La cédula es obligatoria",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getDireccion() == null || request.getDireccion().isBlank()) {
			throw new GenericException("La dirección es obligatoria",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getTelefono() == null || request.getTelefono().isBlank()) {
			throw new GenericException("El teléfono es obligatorio",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getEdad() == null) {
			throw new GenericException("La edad es obligatoria",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		String creacionUser = request.getUsuarioRequest() != null && !request.getUsuarioRequest().isBlank()
				? request.getUsuarioRequest()
				: request.getUsuarioCreacion();
		if (creacionUser == null || creacionUser.isBlank()) {
			throw new GenericException(PersonClientConfigConstants.MSG_MISSING_CREATION_USER,
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
	}


	public void validarActualizarUsuarioClienteUnifiedReqDTO(UsuarioClienteUnifiedReqDTO request) throws GenericException {
		if(request.getIdUsuario() == null) {
			throw new GenericException("El id del usuario es obligatorio",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getIdCliente() == null) {
			throw new GenericException("El id del cliente es obligatorio",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		validarUsuarioClienteUnifiedReqDTO(request);
	}

    public void validarUsuarioClienteUnifiedReqDTO(UsuarioClienteUnifiedReqDTO request) throws GenericException {
		if(request.getNombre() == null || request.getNombre().isBlank()) {
			throw new GenericException("El nombre es obligatorio",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(!request.getNombre().matches("\\p{L}+( \\p{L}+)*")) {
			throw new GenericException("El nombre debe contener solo letras",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getApellido() == null || request.getApellido().isBlank()) {
			throw new GenericException("El apellido es obligatorio",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getCedula() == null || request.getCedula().isBlank()) {
			throw new GenericException("La cédula es obligatoria",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(!request.getApellido().matches("\\p{L}+( \\p{L}+)*")) {
			throw new GenericException("El apellido debe contener solo letras",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getDireccion() == null || request.getDireccion().isBlank()) {
			throw new GenericException("La dirección es obligatoria",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getTelefono() == null || request.getTelefono().isBlank()) {
			throw new GenericException("El teléfono es obligatorio",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getEdad() == null) {
			throw new GenericException("La edad es obligatoria",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getGenero() == null || request.getGenero().isBlank()) {
			throw new GenericException("El género es obligatorio",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getContrasena() == null || request.getContrasena().isBlank()) {
			throw new GenericException("La contraseña es obligatoria",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getEdad() < 0 && request.getEdad() >= 200) {
			throw new GenericException("La edad debe estar entre 1 y 200",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getCedula().length() != 10) {
			throw new GenericException("La cédula debe tener 10 caracteres",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getTelefono().length() != 10) {
			throw new GenericException("El telefono debe tener 10 caracteres",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}

		if (!request.getCedula().matches("\\d+")) {
			throw new GenericException("La cédula debe contener solo dígitos",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		} 

		if (!request.getTelefono().matches("\\d+")) {
			throw new GenericException("La teléfono debe contener solo dígitos",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		} 

		if(request.getDireccion().length() > 300) {
			throw new GenericException("La dirección debe tener menos de 300 caracteres",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getContrasena().length() > 200) {
			throw new GenericException("La contraseña debe tener menos de 200 caracteres",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(request.getContrasena().length() < 4) {
			throw new GenericException("La contraseña es muy corta",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if(!request.getGenero().equals("M") && !request.getGenero().equals("F")) {
			throw new GenericException("El género debe ser F de femenino o M de masculino",
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
	}

	public InfoUsuarioReqDTO validarActualizarInfoUsuario(InfoUsuarioReqDTO requestDTO)
			throws GenericException {
		if (requestDTO.getIdUsuario() == null) {
			throw new GenericException(PersonClientConfigConstants.MSG_ID_REQUIRED,
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}

		if (requestDTO.getUsuarioModificacion() == null) {
			throw new GenericException(PersonClientConfigConstants.MSG_MISSING_CREATION_USER,
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if (requestDTO.getFechaModificacion() == null) {
			throw new GenericException(PersonClientConfigConstants.MSG_MISSING_CREATION_DATE,
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		Optional<InfoUsuario> optionalInfoUsuario= infoUsuarioDAO
				.findById(requestDTO.getIdUsuario());
		InfoUsuario responseEntity = optionalInfoUsuario
				.orElse(infoUsuarioConverter.mappingInfoUsuarioReqDTOtoInfoUsuarioEntity(requestDTO));
		return infoUsuarioConverter
				.mappingInfoUsuarioEntitytoInfoUsuarioReqDTO(responseEntity);
	}

	public InfoUsuario validarEntidadInfoUsuario(ObjectIdDTO requestDTO) throws GenericException {
		if (requestDTO.getObjectId() == null) {
			throw new GenericException(PersonClientConfigConstants.MSG_ID_REQUIRED,
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}

		List<InfoUsuario> infoUsuarios = infoUsuarioDAO.findByIdUsuarioAndEstado(requestDTO.getObjectId(), EnumStatus.ACTIVE.toString());
		if (infoUsuarios == null || infoUsuarios.isEmpty()) {
			throw new GenericException(
					String.format(PersonClientConfigConstants.MSG_ID_NO_EXISTE, +requestDTO.getObjectId()),
					PersonClientAccountMovementConfigConstants.EXISTING_VALUES);
		}
		Optional<InfoUsuario> optionalInfoUsuario = infoUsuarioDAO.findById(requestDTO.getObjectId());
		return optionalInfoUsuario.orElse(null);
	}

	public void validarInfoUsuario(InfoUsuarioReqDTO request) throws GenericException {
		InfoUsuarioReqDTO objNull = new InfoUsuarioReqDTO();
		if (request.equals(objNull)) {
			throw new GenericException(PersonClientConfigConstants.MSG_PARAMETER_REQUIRED,
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
	}

	public boolean usuarioPerfilCambia(InfoUsuarioResDTO db, UsuarioClienteUnifiedReqDTO in) {
		return !Objects.equals(db.getNombre(), in.getNombre())
				|| !Objects.equals(db.getApellido(), in.getApellido())
				|| !Objects.equals(db.getGenero(), in.getGenero())
				|| !Objects.equals(db.getEdad(), in.getEdad())
				|| !Objects.equals(db.getCedula(), in.getCedula())
				|| !Objects.equals(db.getDireccion(), in.getDireccion())
				|| !Objects.equals(db.getTelefono(), in.getTelefono())
				|| (in.getEstado() != null && !in.getEstado().isBlank()
						&& !Objects.equals(db.getEstado(), in.getEstado()));
	}


}
