# Banco App

Componentes e instrucciones para levantar proyecto en Docker y Local. Ademas de las pruebas.

---

## Componentes

El proyecto está organizado en capas para separar responsabilidades y facilitar su mantenimiento:

- `dependecy/person-client-account-movement-dependency`: contiene DTOs, constantes y configuraciones compartidas para gRPC y Kafka.
- `db-layer` (`person-client-repository-postgres-config` y `account-movement-repository-postgres-config`): implementa el acceso a datos en PostgreSQL (entidades, DAOs, handlers, validaciones y conversiones entre DTOs y entidades).
- `core-layer` (`core-person-client` y `core-account-movement`): expone la lógica de negocio de cada MS y la comunicación por gRPC y Kafka.
- `composite-layer/comp-person-client-account-movement`: expone los endpoints HTTP y orquesta la integración entre ambos MS del `core-layer`.

## Despliegue con Docker

#### Requisitos

- Docker Desktop

### Puertos que deben estar disponibles

- `1601` (composite HTTP)
- `1602` (core-person-client HTTP)
- `9090` (core-person-client gRPC)
- `1603` (core-account-movement HTTP)
- `9091` (core-account-movement gRPC)
- `5433` (PostgreSQL expuesto por Docker)
- `19092` (Kafka expuesto por Docker)

En el caso que algun puerto no este diponible, se debe modificar los puertos en el archivo .env que esta en la raiz del proyecto

### Levantar proyecto

Desde la raiz del proyecto:

```bash
docker compose up --build -d
```

### Bajar el proyecto

Detener contenedores:

```bash
docker compose down
```

---

## Despliegue local

### Requisitos

- Java 17 (JDK)
- Maven 3.9+
- PostgreSQL
- Kafka

### Puertos que deben estar disponibles

- `1601` (composite HTTP)
- `1602` (core-person-client HTTP)
- `9090` (core-person-client gRPC)
- `1603` (core-account-movement HTTP)
- `9091` (core-account-movement gRPC)
- `5432` (PostgreSQL)
- `9092` (Kafka)

### Pasos

1. Crear base de datos `db_banco`.
2. Ejecutar `BaseDatos.sql` en PostgreSQL.
3. Levantar Kafka local.

```bash
cd docker/kafka-local
docker compose up -d
```

4. Compilar person-client-account-movement-dependency

```bash
cd dependecy/person-client-account-movement-dependency
mvn clean install -DskipTests
```
(Se debe esperar a que se compile la dependencia)

5. Compilar person-client-repository-postgres-confi

```bash
cd db-layer/person-client-repository-postgres-config
mvn clean install -DskipTests
```

6. Compilar account-movement-repository-postgres-config

```bash
cd db-layer/account-movement-repository-postgres-config
mvn clean install -DskipTests
```

(Se debe esperar a que se compile los 2 db-layer)

7. Compilar y ejecutar core-person-client

Actualizar las credenciales de la base de datos postgres `db_banco` en el archivo application.properties:

```bash
core-layer/core-person-client/src/main/resources/application.properties
```
Laves a modificar con las credenciales de su base de datos `db_banco`:

```bash
resource-config.datasource.username
resource-config.datasource.password
```

Ejecutar los comandos para compilar y ejecutar: 

```bash
cd core-layer/core-person-client
mvn clean install -DskipTests
java -jar target/core-person-client-2.0.2-RELEASE.jar
```

8. Compilar y ejecutar core-account-movement

Actualizar las credenciales de la base de datos `db_banco` postgres en el archivo application.properties:

```bash
core-layer/core-account-movement/src/main/resources/application.properties
```

Laves a modificar con las credenciales de su base de datos `db_banco`:

```bash
resource-config.datasource.username
resource-config.datasource.password
```

Ejecutar los comandos para compilar y ejecutar: 

```bash
cd core-layer/core-account-movement
mvn clean install -DskipTests
java -jar target/core-account-movement-2.0.2-RELEASE.jar
```

9. Compilar y ejecutar comp-person-client-account-movement

```bash
cd composite-layer/comp-person-client-account-movement
mvn clean install -DskipTests
java -jar target/comp-person-client-account-movement-2.0.2-RELEASE.jar
```

### Bajar el proyecto local

- Detener cada servicio con `Ctrl + C`.
- Kafka

```bash
cd docker/kafka-local
docker compose down
```

---

## Pruebas

### Pruebas unitarias

Los reportes estan en la ruta:

```bash
cd reporte-unitarias/reports
```

Si se requiere ejecutar se puede mediante los comandos:

```bash
cd db-layer/person-client-repository-postgres-config
mvn test
```

### Pruebas de integracion

Los reportes estan en la ruta:

```bash
cd reporte-integracion/karate-reports
```

Si se requiere ejecutar las pruebas de integración se debe tener todo el proyecto levantado de forma local y ejecutar los siguintes comandos:

```bash
cd composite-layer/comp-person-client-account-movement
mvn test
```

### Pruebas con postman

Importar en Postman:

- `postman/App Banco (comp-person-client-account-movement).postman_collection.json`

Configurar el ambiente con la URL del composite (ejemplo: `http://localhost:1601`) y ejecutar los requests.
