# Payment Microservice

Microservicio de pagos construido con Node.js y Express que simula transacciones de pago exitosas.

## Tecnologías

- Node.js 20
- Express 4.18.3
- CORS 2.8.5

## Estructura

```
payment-microservice/
├── Dockerfile
├── package.json
└── src/
    └── server.js       # Código fuente del servidor
```

## Funcionalidad

Este microservicio es un **simulador de pagos**. Siempre retorna `SUCCESS` sin validar contra pasarelas de pago reales. Genera un `transactionId` único con formato `SIM-{timestamp}`.

## Endpoints

| Método | URL | Descripción | Body |
|--------|-----|-------------|------|
| `GET` | `/health` | Health check | - |
| `POST` | `/payments/simulate` | Simular pago exitoso | `{ registrationId, nombre, apellido, numeroDocumento }` |

### Ejemplo POST

```http
POST http://localhost:8081/payments/simulate
Content-Type: application/json

{
  "registrationId": 1,
  "nombre": "Ana",
  "apellido": "García",
  "numeroDocumento": "12345678"
}
```

Respuesta:
```json
{
  "status": "SUCCESS",
  "message": "Pago simulado exitosamente",
  "transactionId": "SIM-1696500000000",
  "registrationId": 1,
  "payer": {
    "nombre": "Ana",
    "apellido": "García",
    "numeroDocumento": "12345678"
  }
}
```

### Ejemplo GET /health

```json
{
  "status": "UP",
  "service": "payment-microservice"
}
```

## Variables de entorno

| Variable | Valor por defecto | Descripción |
|----------|-------------------|-------------|
| `PORT` | `8081` | Puerto del servidor |

## Ejecutar

### Con Docker (recomendado)

```bash
# Desde la raíz del proyecto
docker compose up --build payment-microservice
```

### Localmente (sin Docker)

Requiere Node.js 20+ instalado.

```bash
cd payment-microservice
npm install
npm start
```

El servicio estará disponible en `http://localhost:8081`.

## Dependencia

No tiene dependencias de otros servicios. Es un servicio independiente.
