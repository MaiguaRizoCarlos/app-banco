package com.personclient.repository.postgres.handler.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.personclient.repository.postgres.dao.InfoClienteDAO;
import com.personclient.repository.postgres.entity.InfoCliente;
import com.personclient.repository.postgres.utils.InfoClienteConverter;
import com.personclient.repository.postgres.utils.InfoClienteValidators;
import com.personclient.repository.postgres.utils.ResourceValidators;
import com.personclientaccountmovement.dto.InfoClienteReqDTO;
import com.personclientaccountmovement.dto.InfoClienteResDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* Pruebas unitarias del manejador de InfoCliente.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@ExtendWith(MockitoExtension.class)
class InfoClienteHandlerImplTest {

	@Mock
	private ResourceValidators resourceValidators;

	@Mock
	private InfoClienteValidators infoClienteValidators;

	@Mock
	private InfoClienteDAO infoClienteDAO;

	@Mock
	private InfoClienteConverter infoClienteConverter;

	@InjectMocks
	private InfoClienteHandlerImpl handler;

	@Test
	void saveInfoCliente_delegaEnDaoYDevuelveDto() throws GenericException {
		InfoClienteReqDTO req = new InfoClienteReqDTO();
		req.setUsuarioId(5L);
		req.setContrasena("secret");

		InfoCliente mapped = new InfoCliente();
		mapped.setUsuarioId(5L);
		mapped.setContrasena("secret");

		InfoCliente persisted = new InfoCliente();
		persisted.setIdCliente(100L);
		persisted.setUsuarioId(5L);

		InfoClienteResDTO expected = InfoClienteResDTO.builder().idCliente(100L).usuarioId(5L).build();

		doNothing().when(infoClienteValidators).validarGuardarInfoCliente(any(InfoClienteReqDTO.class));
		when(infoClienteConverter.mappingInfoClienteReqDTOtoInfoClienteEntity(any(InfoClienteReqDTO.class)))
				.thenReturn(mapped);
		when(infoClienteDAO.save(mapped)).thenReturn(persisted);
		when(infoClienteConverter.mappingInfoClienteEntitytoInfoClienteResDTO(persisted)).thenReturn(expected);

		InfoClienteResDTO result = handler.saveInfoCliente(req);

		assertThat(result.getIdCliente()).isEqualTo(100L);
		assertThat(result.getUsuarioId()).isEqualTo(5L);
		verify(infoClienteDAO).save(mapped);
		verify(infoClienteValidators).validarGuardarInfoCliente(any(InfoClienteReqDTO.class));
	}
}
