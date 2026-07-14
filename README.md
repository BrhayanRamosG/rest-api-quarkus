# REST API - Quarkus

API REST reactiva construida con Quarkus, arquitectura hexagonal y programación funcional. Consume APIs externas (OpenWeatherMap y GoRest) como servicios de backend.

## Tecnologías

- Java 21
- Quarkus 3.17.5
- RESTEasy Reactive + Mutiny
- MapStruct
- Lombok
- Maven
- JUnit 5 + Mockito + WireMock + JSONAssert
- JaCoCo (cobertura)
- Checkstyle (estilo de código basado en Google)
- Docker + Docker Compose


## Endpoints

### Weather (OpenWeatherMap)

| Método | Path | Descripción |
|--------|------|-------------|
| GET | `/api/v1/weather/{lat}/{lon}` | Consultar clima por coordenadas |

### Users (GoRest)

| Método | Path | Descripción |
|--------|------|-------------|
| GET | `/api/v1/users` | Listar usuarios |
| GET | `/api/v1/users/{id}` | Buscar usuario por ID |
| POST | `/api/v1/users` | Crear usuario |
| PUT | `/api/v1/users/{id}` | Actualizar usuario |
| DELETE | `/api/v1/users/{id}` | Eliminar usuario |

## Requisitos

- Java 21+
- Maven 3.9+ (o usar el wrapper incluido `./mvnw`)
- Docker y Docker Compose (para ejecución en contenedor)

## Variables de entorno

| Variable | Descripción |
|----------|-------------|
| `OPENWEATHERMAP_API_KEY` | API key de OpenWeatherMap |
| `GOREST_TOKEN` | Bearer token de GoRest (obtener en https://gorest.in) |

Crear archivo `.env` a partir del template:

```bash
cp .env.example .env
```

## Ejecución

### Modo desarrollo (JVM)

```bash
OPENWEATHERMAP_API_KEY=tu_key GOREST_TOKEN=tu_token ./mvnw quarkus:dev
```

### Docker Compose

```bash
docker compose up --build
```

La aplicación estará disponible en `http://localhost:8080/api/`.

## Tests

Ejecutar tests unitarios:

```bash
./mvnw test
```

Ejecutar tests unitarios + integración + cobertura:

```bash
./mvnw verify
```

Ver reporte de cobertura:

```bash
open target/site/jacoco/index.html
```

Ejecutar solo checkstyle:

```bash
./mvnw checkstyle:check
```

## Ejemplos de uso

Consultar clima:

```bash
curl "http://localhost:8080/api/v1/weather/14.64/-90.51"
```

Crear usuario:

```bash
curl -X POST "http://localhost:8080/api/v1/users" \
  -H "Content-Type: application/json" \
  -d '{"name": "Juan Perez", "email": "juan@example.com", "gender": "male", "status": "active"}'
```

Listar usuarios:

```bash
curl "http://localhost:8080/api/v1/users"
```

Buscar usuario:

```bash
curl "http://localhost:8080/api/v1/users/1"
```

Actualizar usuario:

```bash
curl -X PUT "http://localhost:8080/api/v1/users/1" \
  -H "Content-Type: application/json" \
  -d '{"name": "Juan Updated", "email": "juan@example.com", "gender": "male", "status": "inactive"}'
```

Eliminar usuario:

```bash
curl -X DELETE "http://localhost:8080/api/v1/users/1"
```
