# Backend - Classical Events API

API REST construida con Spring Boot que gestiona los registros de eventos musicales clásicos.

## Tecnologías

- Java 21
- Spring Boot 3.3.4
- Spring Data JPA (Hibernate)
- PostgreSQL Driver
- Maven 3.9.9

## Estructura

```
backend/
├── Dockerfile
├── pom.xml
└── src/main/java/com/example/events/
    ├── ClassicalEventsApplication.java      # Punto de entrada
    ├── EventRegistration.java               # Entidad JPA
    ├── EventRegistrationRepository.java     # Repositorio
    ├── EventRegistrationService.java        # Lógica de negocio
    ├── EventRegistrationController.java     # Controlador REST
    ├── EventRegistrationResponse.java       # DTO de respuesta
    ├── RegistrationRequest.java             # DTO de entrada
    ├── PaymentClient.java                   # Cliente HTTP (pagos)
    ├── PaymentRequest.java                  # DTO request pagos
    └── PaymentResponse.java                 # DTO response pagos
```

## Endpoints

| Método | URL | Descripción | Body |
|--------|-----|-------------|------|
| `POST` | `/api/registrations` | Crear registro | `{ "nombre", "apellido", "numeroDocumento" }` |
| `GET` | `/api/registrations` | Listar registros | - |

### Ejemplo POST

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

## Variables de entorno

| Variable | Valor por defecto | Descripción |
|----------|-------------------|-------------|
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://localhost:5432/events_db` | URL JDBC |
| `SPRING_DATASOURCE_USERNAME` | `events_user` | Usuario BD |
| `SPRING_DATASOURCE_PASSWORD` | `events_password` | Password BD |
| `PAYMENT_SERVICE_URL` | `http://localhost:8081` | URL microservicio pagos |

## Ejecutar

### Con Docker (recomendado)

```bash
# Desde la raíz del proyecto
docker compose up --build backend
```

### Localmente (sin Docker)

Requiere Java 21 y Maven instalados, y PostgreSQL corriendo en el puerto 5432.

```bash
cd backend
mvn clean package -DskipTests
java -jar target/*.jar  or java -jar target\classical-events-backend-1.0.0.jar

```

## Flujo de registro

1. Recibe `POST /api/registrations` con los datos del asistente
2. Crea el registro en BD con `paymentStatus = "PENDING"`
3. Llama al microservicio de pagos (`POST /payments/simulate`)
4. Actualiza `paymentStatus` con la respuesta (`SUCCESS` o `UNKNOWN`)
5. Retorna la respuesta al cliente

## Puerto

- **8080** (exposto al host)
