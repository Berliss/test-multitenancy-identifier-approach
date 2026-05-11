# test-multitenancy-identifier-approach

## Descripción general

Este proyecto es una aplicación **Spring Boot** orientada a probar un enfoque de **multitenancy basado en identificador de tenant**.

La idea principal es manejar datos separados por tenant usando **PostgreSQL**, donde cada tenant tiene su propio esquema de base de datos.

Ejemplos de tenants utilizados por el proyecto:

- `tenant_1`
- `tenant_2`

La API identifica el tenant mediante el header HTTP:

```http
X-Tenant-Id: tenant_1
```

o:

```http
X-Tenant-Id: tenant_2
```

Con este valor, la aplicación puede determinar contra qué tenant o esquema debe trabajar.


## Docker Compose

El archivo `docker-compose.yml` define un servicio de PostgreSQL:

```yaml
services:
  postgres:
    image: postgres:16
    environment:
      POSTGRES_DB: demo
      POSTGRES_USER: admin
      POSTGRES_PASSWORD: secret
    ports:
      - "5432:5432"
```

Este servicio:

- Usa la imagen `postgres:16`.
- Crea una base de datos llamada `demo`.
- Expone PostgreSQL en el puerto local `5432`.
- Define credenciales para un entorno local de desarrollo.
- Permite ejecutar la aplicación sin instalar PostgreSQL directamente en la máquina.

Esta configuración está pensada principalmente para desarrollo local y pruebas del enfoque multitenant.

---

## Configuración de la aplicación

La configuración principal está en:

```text
src/main/resources/application.yml
```

La aplicación configura JPA de la siguiente forma:

```yaml
spring:
  application:
    name: test-multitenancy-identifier-approach
  jpa:
    show-sql: true
    hibernate:
      ddl-auto: none
    properties:
      hibernate:
        format_sql: true
```

Puntos importantes:

- `show-sql: true`: muestra las consultas SQL generadas por Hibernate.
- `format_sql: true`: formatea el SQL para que sea más legible.
- `ddl-auto: none`: Hibernate no crea ni actualiza automáticamente las tablas.
- La estructura de base de datos se maneja mediante Flyway.

---

## Migraciones de base de datos

Las migraciones se encuentran en:

```text
src/main/resources/db/migration
```

Actualmente existe una migración inicial:

```text
V1__init.sql
```

Esta migración realiza las siguientes tareas:

1. Crea una tabla común de tenants llamada `tb_tenant`.
2. Inserta tenants iniciales:
    - `tenant_1`
    - `tenant_2`
3. Crea un schema para cada tenant:
    - `tenant_1`
    - `tenant_2`
4. Crea una tabla `tb_person` dentro de cada schema.
5. Inserta datos iniciales distintos en cada tenant.

Esto confirma que el enfoque del proyecto es **schema-per-tenant**, es decir, cada tenant tiene su propio schema dentro de PostgreSQL.

---

## Carpeta `requests`

El proyecto incluye una carpeta llamada:

```text
requests
```

Dentro se encuentra el archivo:

```text
intelliij_request.http
```

Este archivo contiene requests HTTP que pueden ejecutarse directamente desde IntelliJ IDEA usando el HTTP Client integrado.

El objetivo de esta carpeta es facilitar las pruebas manuales de la API sin necesidad de usar herramientas externas como Postman o cURL.

---

## Requests para `tenant_1`

El archivo incluye requests para consultar, crear y listar personas dentro del tenant `tenant_1`.

### Consultar persona por ID

```http
GET http://localhost:8080/api/v1/person/1
X-Tenant-Id: tenant_1
```

### Crear persona

```http
POST http://localhost:8080/api/v1/person
Content-Type: application/json
X-Tenant-Id: tenant_1

{
  "firstName": "John",
  "lastName": "Doe"
}
```

### Listar personas

```http
GET http://localhost:8080/api/v1/person
X-Tenant-Id: tenant_1
```

---

## Requests para `tenant_2`

También existen requests equivalentes para el tenant `tenant_2`.

### Consultar persona por ID

```http
GET http://localhost:8080/api/v1/person/1
X-Tenant-Id: tenant_2
```

### Crear persona

```http
POST http://localhost:8080/api/v1/person
Content-Type: application/json
X-Tenant-Id: tenant_2

{
  "firstName": "Carl",
  "lastName": "Hernandez"
}
```

### Listar personas

```http
GET http://localhost:8080/api/v1/person
X-Tenant-Id: tenant_2
```

Estos requests permiten validar que los datos de cada tenant se mantienen separados.

---

## Requests comunes

También existe una request para consultar los tenants disponibles:

```http
GET http://localhost:8080/api/v1/tenant
X-Tenant-Id: tenant_1
```

Esto sugiere que la aplicación expone un endpoint para listar los tenants registrados en la base de datos.

---

## Resumen

Este proyecto es una prueba práctica de **multitenancy con Spring Boot, JPA, Hibernate y PostgreSQL**.

El enfoque general es:

- Una sola aplicación Spring Boot.
- Una base de datos PostgreSQL.
- Un schema por tenant.
- Identificación del tenant mediante el header `X-Tenant-Id`.
- Migraciones gestionadas con Flyway.
- PostgreSQL levantado localmente mediante Docker Compose.
- Requests HTTP listos para ejecutar desde IntelliJ IDEA.

En pocas palabras, el proyecto permite experimentar con aislamiento de datos por tenant usando schemas en PostgreSQL.