# Kafka local (Docker) para desarrollo en el host

Sí: puedes tener Kafka **solo en Docker** y que tus microservicios Spring corriendo **en tu máquina** (IDE o `mvn spring-boot:run`) se conecten con:

`spring.kafka.bootstrap-servers=localhost:9092`

Este compose levanta un broker KRaft con dos listeners:

- **EXTERNAL** `localhost:9092` → para clientes en el host (tu JVM local).
- **PLAINTEXT** `kafka:29092` → para el contenedor `kafka-topics-init` dentro de la misma red Docker.

`KAFKA_AUTO_CREATE_TOPICS_ENABLE` está en `false`; el servicio `kafka-topics-init` crea los tópicos al arrancar.

## Tópicos que se crean

| Tópico | Uso |
|--------|-----|
| `person-client.interop.requests` | Request-reply account-movement → person-client |
| `person-client.interop.replies` | Respuestas del request-reply |
| `personClientAsync` | Nombre usado en `kafka.client.topic.map` del composite (person-client) |
| `accountMovementAsync` | Nombre usado en `kafka.client.topic.map` del composite (account-movement) |

## Pasos

Desde la raíz del repo:

```bash
cd docker/kafka-local
docker compose up -d
```

Espera a que termine `kafka-topics-init` (revisa logs una vez):

```bash
docker compose logs kafka-topics-init
docker compose ps
```

Comprueba tópicos desde el host (requiere cliente Kafka local o usar `docker run`):

```bash
docker compose exec kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server kafka:29092 --list
```

## Parar

```bash
docker compose down
```

## Notas

- El puerto **9092** del host debe estar libre. Si lo cambias, actualiza también `spring.kafka.bootstrap-servers` en los `application.properties` de los servicios.
- PostgreSQL y los tres microservicios los sigues levantando aparte (local o el `docker-compose.yml` de la raíz).
