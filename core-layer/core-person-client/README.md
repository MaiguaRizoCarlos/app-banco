# core-person-client

Servicio core para gestion y sincronizacion de informacion de clientes/personas, con integraciones gRPC y Kafka.

## Configuracion local

1. Copiar `application.properties.dist` a `src/main/resources/application.properties`.
2. Configurar PostgreSQL local en `resource-config.datasource.*`.
3. Configurar Kafka y destinos gRPC segun tu entorno.
4. Ejecutar:


## Propiedades principales

| Clave | Descripcion |
| --- | --- |
| `aplicacion.nombre` | Nombre del servicio. |
| `server.port` | Puerto HTTP del servicio. |
| `path.webservice` | Prefijo base de los endpoints. |
| `resource-config.datasource.*` | Parametros de conexion a base de datos. |
| `spring.datasource.hikari.*` | Pool de conexiones Hikari. |
| `spring.jpa.properties.hibernate.dialect` | Dialecto de Hibernate. |
| `javax.persistence.lock.timeout` | Timeout de bloqueo JPA. |
| `spring.kafka.bootstrap-servers` | Servidores Kafka. |
| `kafka.client.topic.map` | Mapeo de topicos Kafka. |
| `grpc.client.timeout.*` | Timeouts del cliente gRPC. |
| `grpc.client-server.map` | Mapeo de destinos gRPC. |
| `grpc.server.port` | Puerto del servidor gRPC. |
| `springdoc.*` | Configuracion OpenAPI/Swagger. |
| `management.endpoint.health.show-details` | Detalle de health checks. |
| `management.endpoints.web.exposure.include` | Endpoints de actuator expuestos. |
| `management.endpoint.shutdown.enabled` | Habilita endpoint shutdown. |
