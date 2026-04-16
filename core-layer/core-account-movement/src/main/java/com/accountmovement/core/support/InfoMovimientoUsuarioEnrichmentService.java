package com.accountmovement.core.support;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.accountmovement.core.bo.IPersonClientMessageProducer;
import com.personclientaccountmovement.dto.InfoMovimientoReporteResDTO;
import com.personclientaccountmovement.dto.ObjectIdDTO;
import com.personclientaccountmovement.dto.UsuarioClienteUnifiedResDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* Enriquecimiento de reportes de movimiento con datos de usuario.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class InfoMovimientoUsuarioEnrichmentService {

	Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private IPersonClientMessageProducer personClientMessageProducer;

	@Autowired
	@Qualifier("personClientEnrichmentExecutor")
	private Executor personClientEnrichmentExecutor;

	public List<InfoMovimientoReporteResDTO> toUnifiedList(List<InfoMovimientoReporteResDTO> list,
			String userRequestHint) {
				log.info("Metodo core toUnifiedList iniciado");
		Set<Long> distinctIds = new LinkedHashSet<>();
		for (InfoMovimientoReporteResDTO r : list) {
			if (r.getUsuarioId() != null) {
				distinctIds.add(r.getUsuarioId());
			}
		}
		Map<Long, UsuarioClienteUnifiedResDTO> cache = new ConcurrentHashMap<>();
		List<CompletableFuture<Void>> futures = new ArrayList<>();
		for (Long usuarioId : distinctIds) {
			futures.add(CompletableFuture.runAsync(() -> {
				UsuarioClienteUnifiedResDTO u = safeRetrieveUsuario(usuarioId, userRequestHint);
				if (u != null) {
					cache.put(usuarioId, u);
				}
			}, personClientEnrichmentExecutor));
		}
		CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new)).join();

		List<InfoMovimientoReporteResDTO> out = new ArrayList<>();
		for (InfoMovimientoReporteResDTO r : list) {
			out.add(buildUnified(r, cache));
		}
		return out;
	}

	private InfoMovimientoReporteResDTO buildUnified(InfoMovimientoReporteResDTO res,
			Map<Long, UsuarioClienteUnifiedResDTO> cache) {
				log.info("Metodo core buildUnified iniciado");
		String nombre = null;
		String apellido = null;
		if (res.getUsuarioId() != null) {
			UsuarioClienteUnifiedResDTO u = cache.get(res.getUsuarioId());
			if (u != null) {
				nombre = u.getNombre();
				apellido = u.getApellido();
			}
		}
		return InfoMovimientoReporteResDTO.builder()
				.fecha(res.getFecha())
				.usuarioId(res.getUsuarioId())
				.nombre(nombre)
				.apellido(apellido)
				.numeroCuenta(res.getNumeroCuenta())
				.tipoCuentaNombre(res.getTipoCuentaNombre())
				.saldoInicial(res.getSaldoInicial())
				.estado(res.getEstado())
				.movimiento(res.getMovimiento())
				.saldoDisponible(res.getSaldoDisponible())
				.build();
	}

	private UsuarioClienteUnifiedResDTO safeRetrieveUsuario(Long usuarioId, String userRequestHint) {
		log.info("Metodo core safeRetrieveUsuario iniciado");
		try {
			return personClientMessageProducer.retrieveInfoUsuario(
					ObjectIdDTO.builder().objectId(usuarioId).build(),
					userRequestHint);
		} catch (GenericException e) {
			return null;
		}
	}
}
