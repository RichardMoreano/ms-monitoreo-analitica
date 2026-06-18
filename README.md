# Innovatech Solutions - MS Monitoreo y Analítica

Microservicio basado en Spring Boot encargado de la ingesta, persistencia y agregación estadística de eventos de telemetría y métricas de rendimiento operacional generados por los componentes del ecosistema Innovatech.

## Resumen Técnico

- **Nombre del Módulo:** `innovatech-ms-monitoreo-analitica` (Contenedor: `ms-monitoreo-analitica`)
- **Tecnologías Core:** Java 17, Spring Boot 3.x, Spring Data JPA, Hibernate, PostgreSQL.
- **Puerto Base (Host):** `8084` (Consumido internamente por el BFF mediante resolución DNS de Docker).
- **Capacidades Analíticas:** Computación en capa de persistencia de tasas de error y cálculo de medias móviles de latencia (`PERFORMANCE`).

---

## Estructura de la Arquitectura

- `controller/MonitoreoController.java` — Endpoints REST expuestos bajo la ruta base unificada `/api/v2/monitoreo`.
- `service/` — Capa de negocio (interfaz `MonitoreoService` e implementación `MonitoreoServiceImpl`).
- `repository/MetricaRepository.java` — Consultas de agregación nativas y JPQL para la generación del dashboard.
- `model/Metrica.java` — Entidad JPA mapeada a la tabla relacional `metricas`.
- `dto/` — Contratos de transferencia de datos (`EventoMetricaRequest`, `MetricaResumenResponse` y `DashboardAnaliticoResponse`).

---

## Contratos de API (Endpoints)

**Ruta Base:** `/api/v2/monitoreo`

### 1. Ingesta de Eventos de Telemetría

- **Método:** `POST`
- **Path:** `/api/v2/monitoreo/eventos`

#### Payload de Entrada

```json
{
  "tipoEvento": "INFO",
  "componente": "BFF",
  "descripcion": "Usuario autenticado correctamente",
  "duracionMs": 120,
  "usuarioId": 42
}
```

#### Respuesta Exitosa

```http
201 Created
```

Retorna el objeto persistido incluyendo:

- Identificador único (`id`)
- Fecha de registro (`fechaRegistro`)

---

### 2. Obtención de Métricas Consolidadas (Dashboard)

- **Método:** `GET`
- **Path:** `/api/v2/monitoreo/dashboard`

#### Respuesta Exitosa

```json
{
  "totalEventos": 234,
  "totalErrores": 5,
  "promedioLatenciaMs": 342.5,
  "ultimosEventos": [
    {
      "id": 123,
      "tipoEvento": "ERROR",
      "componente": "MS",
      "descripcion": "NullPointerException en servicio de proyectos",
      "duracionMs": 10,
      "usuarioId": null,
      "fechaRegistro": "2026-06-18T15:59:00"
    }
  ]
}
```

---

### 3. Histórico de Eventos

- **Método:** `GET`
- **Path:** `/api/v2/monitoreo/eventos`

#### Respuesta Exitosa

```http
200 OK
```

Retorna una colección de objetos `MetricaResumenResponse`.

---

## Parámetros de Configuración

El microservicio requiere las siguientes variables de entorno para conectarse a la instancia compartida de PostgreSQL:

```properties
SPRING_DATASOURCE_URL=jdbc:postgresql://postgres-db:5432/innovatech_db
SPRING_DATASOURCE_USERNAME=admin
SPRING_DATASOURCE_PASSWORD=supersecretpassword
SERVER_PORT=8084
```

---

# Instrucciones de Ejecución

## Opción 1: Desarrollo Local (Maven Wrapper)

```bash
cd innovatech-ms-monitoreo-analitica

./mvnw spring-boot:run
```

---

## Opción 2: Empaquetado y Despliegue con Docker

### Compilar aplicación

```bash
./mvnw clean package -DskipTests
```

### Construir imagen Docker

```bash
docker build -t innovatech-ms-monitoreo-analitica .
```

### Ejecutar contenedor

```bash
docker run -p 8084:8084 \
  -e SPRING_DATASOURCE_URL="jdbc:postgresql://host.docker.internal:5432/innovatech_db" \
  -e SPRING_DATASOURCE_USERNAME="admin" \
  -e SPRING_DATASOURCE_PASSWORD="supersecretpassword" \
  innovatech-ms-monitoreo-analitica
```

---

# Estrategia de Testing

Las pruebas automatizadas permiten validar:

- Persistencia de eventos de telemetría.
- Cálculo de métricas agregadas.
- Consultas de dashboard.
- Validación de DTOs.
- Operaciones CRUD sobre métricas.

### Ejecutar pruebas

```bash
./mvnw test
```

---

# Flujo de Integración en el Ecosistema

## Integración con el BFF

El servicio BFF consume directamente el microservicio utilizando la dirección interna de Docker:

```text
http://ms-monitoreo-analitica:8084
```

## Integración con el Frontend

El Frontend no accede directamente al microservicio.

El flujo de comunicación es:

```text
Frontend
    ↓
API Gateway
    ↓
BFF
    ↓
MS Monitoreo y Analítica
```

Esta estrategia desacopla la capa analítica del tráfico externo y centraliza las políticas de seguridad, autenticación y agregación de datos en el Gateway y el BFF.