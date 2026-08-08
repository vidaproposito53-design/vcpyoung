# Database - PostgreSQL

Base de datos PostgreSQL 16 que almacena los registros de asistencia a eventos musicales clásicos.

## Tecnología

- PostgreSQL 16 (Alpine Linux)
Host          │ localhost       │
│ Puerto        │ 5432            │
│ Base de datos │ events_db       │
│ Usuario       │ events_user     │
│ Contraseña    │ events_password 

## Esquema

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

| Columna | Tipo | Descripción |
|---------|------|-------------|
| `id` | BIGSERIAL | Identificador único (autoincremental) |
| `nombre` | VARCHAR(100) | Nombre del asistente |
| `apellido` | VARCHAR(100) | Apellido del asistente |
| `numero_documento` | VARCHAR(50) | Número de documento |
| `payment_status` | VARCHAR(30) | Estado del pago (PENDING, SUCCESS, UNKNOWN) |
| `created_at` | TIMESTAMP | Fecha de creación del registro |

## Variables de entorno

| Variable | Valor | Descripción |
|----------|-------|-------------|
| `POSTGRES_DB` | `events_db` | Nombre de la base de datos |
| `POSTGRES_USER` | `events_user` | Usuario de PostgreSQL |
| `POSTGRES_PASSWORD` | `events_password` | Password de PostgreSQL |

## Ejecutar

### Con Docker (recomendado)

```bash
# Desde la raíz del proyecto
docker compose up --build database
```

### Localmente (sin Docker)

Instalar PostgreSQL 16 y ejecutar el script de inicialización:

```bash
# Crear la base de datos
createdb events_db

# Ejecutar el esquema
psql -U events_user -d events_db -f init/001-init.sql
```

## Persistencia

Los datos se mantienen en el volumen Docker `postgres_data` montado en `/var/lib/postgresql/data`.

## Puerto

- **5432** (exposto al host)

## Inicialización automática

El script `init/001-init.sql` se ejecuta automáticamente en el primer arranque del contenedor, creando la tabla necesaria.
