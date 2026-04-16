# core-account-movement

Servicio core para operaciones de movimientos de cuenta y comunicacion gRPC/Kafka.

## Configuracion local

1. Copiar `application.properties.dist` a `src/main/resources/application.properties`.
2. Configurar PostgreSQL local con los valores de `resource-config.datasource.*`.
3. Configurar Kafka y destinos gRPC.
4. Ejecutar:

## Propiedades principales

| Clave | Descripcion |
| --- | --- |
| `aplicacion.nombre` | Nombre del servicio. |
| `server.port` | Puerto HTTP del servicio. |
| `path.webservice` | Prefijo base de la API REST. |
| `resource-config.datasource.*` | Parametros de conexion a base de datos. |
| `spring.datasource.hikari.*` | Pool de conexiones Hikari. |
| `spring.jpa.properties.hibernate.dialect` | Dialecto de Hibernate para PostgreSQL. |
| `javax.persistence.lock.timeout` | Timeout de bloqueo JPA. |
| `spring.kafka.bootstrap-servers` | Servidores Kafka. |
| `kafka.client.topic.map` | Mapeo de topicos Kafka. |
| `grpc.client.timeout.*` | Timeouts del cliente gRPC. |
| `grpc.client-server.map` | Mapeo de clientes gRPC. |
| `grpc.server.port` | Puerto del servidor gRPC. |

