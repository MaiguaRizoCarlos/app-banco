package com.personclient.core;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.servlet.DispatcherServlet;

import com.personclient.core.config.GrpcServerConfiguration;
import com.personclient.core.handler.impl.ClienteHandlerImpl;
import com.personclient.core.handler.impl.UsuarioHandlerImpl;
import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.integration.dispatcher.AnythingDispatcher;
import com.personclientaccountmovement.integration.dto.request.GenericRequestDTO;

/**
* Aplicación Spring Boot del núcleo PersonClient.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
@ComponentScan({ "com.personclient", "com.personclientaccountmovement" })
@EnableScheduling
public class PersonClientAppApplication implements ApplicationRunner {

	@Value("${path.webservice}")
	private String pathWebService;

	@Autowired
	private AnythingDispatcher dispatcher;

	@Autowired
	private GrpcServerConfiguration grpcServerConfiguration;

	@Autowired
	private UsuarioHandlerImpl usuarioHandlerImpl;

	@Autowired
	private ClienteHandlerImpl clienteHandlerImpl;

	/**
	 * Punto de entrada de la aplicación.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	public static void main(String[] args) {
		SpringApplication.run(PersonClientAppApplication.class, args)
				.getBean(PersonClientAppApplication.class)
				.runGrpcServer();
	}

	/**
	 * Ejecuta la lógica de arranque definida para la aplicación.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Override
	public void run(ApplicationArguments args) throws Exception {
		registerHandlers();
	}

	/**
	 * Registra en el despachador los manejadores de usuario y cliente de este núcleo.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	private void registerHandlers() {

		// InfoUsuario
		dispatcher.registerSimpleResultHandler(GenericRequestDTO.class,
				usuarioHandlerImpl::saveInfoUsuario,
				PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_INFO_USUARIO_METHOD);
		dispatcher.registerSimpleResultHandler(GenericRequestDTO.class,
				usuarioHandlerImpl::updateInfoUsuario,
				PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_INFO_USUARIO_METHOD);
		dispatcher.registerSimpleResultHandler(GenericRequestDTO.class,
				usuarioHandlerImpl::deleteInfoUsuario,
				PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_INFO_USUARIO_METHOD);
		dispatcher.registerSimpleResultHandler(GenericRequestDTO.class,
				usuarioHandlerImpl::listByInfoUsuario,
				PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_USUARIO_METHOD);
		dispatcher.registerSimpleResultHandler(GenericRequestDTO.class,
				usuarioHandlerImpl::pageListByInfoUsuario,
				PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_INFO_USUARIO_METHOD);
		dispatcher.registerSimpleResultHandler(GenericRequestDTO.class,
				usuarioHandlerImpl::retrieveInfoUsuario,
				PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_RETRIEVE_INFO_USUARIO_METHOD);

		// InfoCliente (esquema DB_MS_CLIENTES)
		dispatcher.registerSimpleResultHandler(GenericRequestDTO.class,
				clienteHandlerImpl::saveInfoCliente,
				PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_SAVE_INFO_CLIENTE_METHOD);
		dispatcher.registerSimpleResultHandler(GenericRequestDTO.class,
				clienteHandlerImpl::updateInfoCliente,
				PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_UPDATE_INFO_CLIENTE_METHOD);
		dispatcher.registerSimpleResultHandler(GenericRequestDTO.class,
				clienteHandlerImpl::deleteInfoCliente,
				PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_DELETE_INFO_CLIENTE_METHOD);
		dispatcher.registerSimpleResultHandler(GenericRequestDTO.class,
				clienteHandlerImpl::listByInfoCliente,
				PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_LIST_BY_INFO_CLIENTE_METHOD);
		dispatcher.registerSimpleResultHandler(GenericRequestDTO.class,
				clienteHandlerImpl::pageListByInfoCliente,
				PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_PAGE_LIST_BY_INFO_CLIENTE_METHOD);
		dispatcher.registerSimpleResultHandler(GenericRequestDTO.class,
				clienteHandlerImpl::retrieveInfoCliente,
				PersonClientAccountMovementConfigConstants.CORE_CONFIG_MGMT_RETRIEVE_INFO_CLIENTE_METHOD);
	}

	/**
	 * Registra el servlet dispatcher con la ruta base configurada en {@code path.webservice}.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	@Bean
	public ServletRegistrationBean<DispatcherServlet> dispatcherRegistration(DispatcherServlet dispatcherServlet) {
		ServletRegistrationBean<DispatcherServlet> bean = new ServletRegistrationBean<>(dispatcherServlet,
				"/" + pathWebService + "/*");
		bean.setAsyncSupported(true);
		bean.setName(pathWebService);
		bean.setLoadOnStartup(1);
		return bean;
	}

	/**
	 * Inicia el servidor gRPC y bloquea el hilo actual hasta el apagado.
	 * 
	 * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
	 * @version 1.0 - Version Inicial
	 * @since 15/04/2026
	 */
	public void runGrpcServer() {
		grpcServerConfiguration.start();
		grpcServerConfiguration.blockUntilShutdown();
	}
}
