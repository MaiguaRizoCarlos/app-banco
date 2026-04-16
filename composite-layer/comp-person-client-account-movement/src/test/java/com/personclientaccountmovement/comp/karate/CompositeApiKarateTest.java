package com.personclientaccountmovement.comp.karate;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

import com.intuit.karate.junit5.Karate;

import com.personclientaccountmovement.comp.PersonClientAccountMovementAppApplication;

/**
* Pruebas de contrato API con Karate en la capa compuesta.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@SpringBootTest(classes = PersonClientAccountMovementAppApplication.class, webEnvironment = WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class CompositeApiKarateTest {

	@LocalServerPort
	int port;

	@BeforeEach
	void setKaratePort() {
		System.setProperty("karate.server.port", String.valueOf(port));
	}

	@Karate.Test
	Karate ApiIntegracionRest() {
		return Karate.run(
			"classpath:karate/persona-cliente-integration.feature",
			"classpath:karate/cuentas-integration.feature",
			"classpath:karate/movimientos-integration.feature",
			"classpath:karate/reporte-integration.feature"
		);
		
	}
}
