# 🔄 Spring-Multidb-Sync

Servicio de sincronización de datos entre dos motores de bases de datos heterogéneos (**MariaDB** como origen y **PostgreSQL** como destino) construido con **Spring Boot 4**, **Java 21** y **Spring Data JPA**.

---

## 🏗️ Arquitectura y Flujo de Datos

La aplicación configura dos `DataSource`, `EntityManagerFactory` y `PlatformTransactionManager` completamente aislados mediante paquetes dedicados (`origen` y `destino`), evitando conflictos de autoconfiguración y garantizando integridad transaccional por registro.

```mermaid
flowchart LR
    Client([Cliente HTTP / cURL]) -->|POST /sync| Controller[SyncController]
    Client -->|GET /estado| Controller
    Controller --> Service[SyncService]
    
    subgraph MariaDB ["MariaDB 11 (Origen - :3307)"]
        TB_O[(Tabla: productos)]
    end
    
    subgraph PostgreSQL ["PostgreSQL 16 (Destino - :5433)"]
        TB_D[(Tabla: productos_destino)]
    end

    Service -->|1. Lee pendientes| TB_O
    Service -->|2. Inserta registros| TB_D
    Service -->|3. Marca sincronizado=true| TB_O
```

---

## 🛠️ Stack Tecnológico

* **Java 21 (LTS)** & **Spring Boot 4.2.0**
* **Spring Data JPA / Hibernate 7** (Multi-DataSource)
* **MariaDB 11** & **PostgreSQL 16**
* **Docker & Docker Compose**
* **Maven** & **Lombok**

---

## 🚀 Puesta en Marcha

### 1. Levantar las bases de datos con Docker
Copia el archivo de variables de entorno y arranca ambos contenedores:

```bash
cp .env.example .env
docker compose up -d
```

### 2. Ejecutar la aplicación Spring Boot
Por defecto conecta a `localhost` (`3307` y `5433`). Si las bases de datos corren en otro servidor, define la variable `DB_HOST`:

```bash
# En local
./mvnw spring-boot:run

# Apuntando a un servidor remoto
DB_HOST=192.168.0.25 ./mvnw spring-boot:run
```

---

## 📡 Endpoints REST y Ejemplos `curl`

### Consultar estado de sincronización (`GET /estado`)
Devuelve cuántos registros están pendientes en MariaDB y cuántos existen en PostgreSQL.

```bash
curl http://localhost:8080/estado
```

**Respuesta:**
```json
{
  "pendientesEnOrigen": 3,
  "totalEnDestino": 0,
  "timestamp": "2026-11-30T17:32:17.716"
}
```

### Ejecutar sincronización (`POST /sync`)
Migra los productos con `sincronizado = false` desde MariaDB hacia PostgreSQL y actualiza su estado.

```bash
curl -X POST http://localhost:8080/sync
```

**Respuesta:**
```json
{
  "estado": "OK",
  "mensaje": "Sincronización completada",
  "registrosSincronizados": 3,
  "timestamp": "2026-11-30T17:32:49.563"
}
```
