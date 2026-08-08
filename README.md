# Classical Events - Registro de Eventos Musicales Clásicos

Aplicación web con arquitectura de microservicios para el registro de asistentes a eventos musicales clásicos. Los usuarios pueden registrarse a través de un formulario web, y el sistema almacena los registros en una base de datos mientras simula un proceso de pago.

## Arquitectura

```
┌──────────────────────────────────────────────────────────────────────┐
│                       events-network (bridge)                        │
│                                                                      │
│  ┌─────────────────┐     ┌─────────────────────────────────────────┐│
│  │    FRONTEND      │     │              BACKEND                    ││
│  │    Angular 18    │────>│    Spring Boot 3.3.4 / Java 21         ││
│  │    Puerto 4200   │     │    Puerto 8080                         ││
│  └─────────────────┘     │                                         ││
│                           │  ┌─────────────┐  ┌──────────────────┐ ││
│                           │  │ JPA/Hibernate│  │ PaymentClient    │ ││
│                           │  └──────┬──────┘  └────────┬─────────┘ ││
│                           └─────────┼──────────────────┼───────────┘│
│                                     │                  │             │
│                      ┌──────────────▼──────┐  ┌───────▼───────────┐│
│                      │    DATABASE          │  │  PAYMENT-MICRO-   ││
│                      │    PostgreSQL 16     │  │  SERVICE (Node)   ││
│                      │    Puerto 5432       │  │  Express :8081    ││
│                      └─────────────────────┘  └───────────────────┘│
└──────────────────────────────────────────────────────────────────────┘
```

## Servicios

| Servicio | Tecnología | Puerto | Descripción |
|----------|------------|--------|-------------|
| `frontend` | Angular 18 + Nginx | 4200 | Interfaz web para registro de asistentes |
| `backend` | Spring Boot 3.3.4 / Java 21 | 8080 | API REST principal |
| `database` | PostgreSQL 16 | 5432 | Almacenamiento de registros |
| `payment-microservice` | Node.js / Express | 8081 | Simulador de pagos |

> **Nota:** Spring Framework/Spring Boot se ejecuta sobre Java. Por eso el backend principal está implementado en Java con Spring Boot, mientras que el microservicio de pago está implementado en JavaScript con Node.js.

## Flujo de la aplicación

1. El usuario ingresa a `http://localhost:4200` y completa el formulario de registro
2. El frontend envía un `POST` a la API del backend con los datos del asistente
3. El backend guarda el registro en PostgreSQL con estado `PENDING`
4. El backend llama al microservicio de pagos para simular la transacción
5. El microservicio de pagos retorna `SUCCESS` (simulación)
6. El backend actualiza el estado del registro a `SUCCESS`
7. El frontend muestra el resultado al usuario

## Requisitos previos

- [Docker](https://docs.docker.com/get-docker/) y [Docker Compose](https://docs.docker.com/compose/install/) instalados

## Ejecutar todo

```bash
docker compose up --build
```

Los servicios estarán disponibles en:

- **Frontend:** http://localhost:4200
- **Backend API:** http://localhost:8080
- **Microservicio de pagos:** http://localhost:8081
- **PostgreSQL:** localhost:5432

## Ejecutar servicios individuales

```bash
# Solo el backend
docker compose up --build backend

# Solo el frontend
docker compose up --build frontend

# Solo la base de datos
docker compose up --build database

# Solo el microservicio de pagos
docker compose up --build payment-microservice
```

## API REST

### Crear registro

```http
POST http://localhost:8080/api/registrations
Content-Type: application/json

{
  "nombre": "Ana",
  "apellido": "García",
  "numeroDocumento": "12345678"
}
```

Respuesta (201 Created):
```json
{
  "id": 1,
  "nombre": "Ana",
  "apellido": "García",
  "numeroDocumento": "12345678",
  "paymentStatus": "SUCCESS"
}
```

### Listar registros

```http
GET http://localhost:8080/api/registrations
```

Respuesta:
```json
[
  {
    "id": 1,
    "nombre": "Ana",
    "apellido": "García",
    "numeroDocumento": "12345678",
    "paymentStatus": "SUCCESS"
  }
]
```

## Variables de entorno

### Backend

| Variable | Valor por defecto | Descripción |
|----------|-------------------|-------------|
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://localhost:5432/events_db` | URL JDBC de PostgreSQL |
| `SPRING_DATASOURCE_USERNAME` | `events_user` | Usuario de BD |
| `SPRING_DATASOURCE_PASSWORD` | `events_password` | Password de BD |
| `PAYMENT_SERVICE_URL` | `http://localhost:8081` | URL del microservicio de pagos |

### Base de datos

| Variable | Valor | Descripción |
|----------|-------|-------------|
| `POSTGRES_DB` | `events_db` | Nombre de la BD |
| `POSTGRES_USER` | `events_user` | Usuario de PostgreSQL |
| `POSTGRES_PASSWORD` | `events_password` | Password de PostgreSQL |

### Microservicio de pagos

| Variable | Valor por defecto | Descripción |
|----------|-------------------|-------------|
| `PORT` | `8081` | Puerto del servidor |

## Base de datos

### Tabla: `event_registrations`

```sql
CREATE TABLE IF NOT EXISTS event_registrations (
  id                BIGSERIAL PRIMARY KEY,
  nombre            VARCHAR(100) NOT NULL,
  apellido          VARCHAR(100) NOT NULL,
  numero_documento  VARCHAR(50)  NOT NULL,
  payment_status    VARCHAR(30)  NOT NULL,
  created_at        TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);
```

La tabla se crea automáticamente en el primer arranque del contenedor de PostgreSQL mediante el script `database/init/001-init.sql`.

## Persistencia

Los datos de PostgreSQL se mantienen en el volumen Docker `postgres_data`. Para eliminar los datos:

```bash
docker compose down -v
```

## Documentación de cada servicio

Cada servicio incluye su propio `README.md` con información específica:

- [Backend](backend/README.md) - API REST con Spring Boot
- [Frontend](frontend/README.md) - SPA con Angular
- [Database](database/README.md) - PostgreSQL
- [Payment Microservice](payment-microservice/README.md) - Microservicio de pagos con Node.js

## Licencia

Ver [LICENSE](LICENSE) para más información.
