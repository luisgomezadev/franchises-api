# API de Franquicias

API REST para administrar franquicias, sus sucursales y los productos de cada sucursal.

**Stack:** Java 17 · Spring Boot 4.1 · Spring Data JPA · MySQL · Docker

## Requisitos

- **Con Docker:** Docker y Docker Compose.
- **Sin Docker:** JDK 17, Maven 3.9 y un MySQL 8 accesible desde la máquina donde corre la API.

## Variables de entorno

La aplicación lee su configuración de variables de entorno. **`DB_USER` y `DB_PASSWORD` son obligatorias**; el resto tiene un valor por defecto.

| Variable | Obligatoria | Por defecto | Descripción |
|---|---|---|---|
| `DB_USER` | Sí | — | Usuario de MySQL |
| `DB_PASSWORD` | Sí | — | Contraseña del usuario de MySQL |
| `DB_HOST` | No | `localhost` | Host o IP del servidor MySQL |
| `DB_PORT` | No | `3306` | Puerto de MySQL |
| `DB_NAME` | No | `franchises` | Nombre de la base de datos |
| `SERVER_PORT` | No | `8080` | Puerto HTTP de la API |
| `MYSQL_ROOT_PASSWORD` | Solo con Docker | — | Contraseña del usuario root del MySQL de `docker compose` |

La URL de conexión resultante es:

```
jdbc:mysql://${DB_HOST}:${DB_PORT}/${DB_NAME}?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
```

Ejemplo de archivo `.env` (se crea copiando `.env.example`):

```bash
# Base de datos (para mvn spring-boot:run contra el MySQL de docker compose)
DB_USER=franchises
DB_PASSWORD=cambia_esta_clave
DB_HOST=localhost
DB_PORT=3307
DB_NAME=franchises

# Solo lo usa docker compose para el usuario root de MySQL
MYSQL_ROOT_PASSWORD=cambia_esta_clave_root

# API
SERVER_PORT=8080
```

## Base de datos

La base de datos se llama **`franchises`** y las tablas (`franchise`, `branch`, `product`) se crean y actualizan automáticamente al arrancar (`spring.jpa.hibernate.ddl-auto=update`).

- **Con Docker Compose:** la base `franchises` se crea sola (`MYSQL_DATABASE`). No tienes que hacer nada.
- **Con un MySQL propio:** debes **crear manualmente la base de datos `franchises`** antes de iniciar la aplicación. La API no la crea por sí sola; si no existe, el arranque falla con un error de conexión.

  ```sql
  CREATE DATABASE franchises CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
  ```

  Además, el usuario configurado en `DB_USER` debe tener permisos sobre ella.

## Ejecutar con Docker (API + MySQL)

Levanta la base de datos y la API juntas:

```bash
cp .env.example .env              # y cambiar las claves
docker compose up -d --build
```

La API queda disponible en `http://localhost:8080`. MySQL se publica solo en `127.0.0.1:3307` de tu máquina.

Para detener los servicios:

```bash
docker compose down        # conserva los datos
docker compose down -v     # borra también el volumen de MySQL
```

## Ejecutar en local (Maven)

1. Asegúrate de tener la base de datos `franchises` (ver sección [Base de datos](#base-de-datos)).
   Si quieres usar solo el MySQL del compose:

   ```bash
   docker compose up -d mysql
   ```

2. Define las variables de entorno:

   ```bash
   cp .env.example .env              # y cambiar las claves
   set -a && . ./.env && set +a
   ```

   Si usas el MySQL del compose, mantén `DB_PORT=3307`. Con un MySQL propio, ajusta `DB_HOST`, `DB_PORT`, `DB_USER` y `DB_PASSWORD`.

3. Inicia la API:

   ```bash
   mvn spring-boot:run
   ```

La API queda disponible en `http://localhost:8080` (o el valor de `SERVER_PORT`).

## Endpoints

Base: `/api/v1`

| Método | Ruta | Cuerpo | Respuesta |
|---|---|---|---|
| POST | `/franchises` | `{"name"}` | 201 |
| PATCH | `/franchises/{fid}` | `{"name"}` | 200 |
| POST | `/franchises/{fid}/branches` | `{"name"}` | 201 |
| PATCH | `/franchises/{fid}/branches/{bid}` | `{"name"}` | 200 |
| POST | `/franchises/{fid}/branches/{bid}/products` | `{"name","stock"}` | 201 |
| PATCH | `/franchises/{fid}/branches/{bid}/products/{pid}` | `{"name"}` | 200 |
| PATCH | `/franchises/{fid}/branches/{bid}/products/{pid}/stock` | `{"stock"}` | 200 |
| DELETE | `/franchises/{fid}/branches/{bid}/products/{pid}` | | 204 |
| GET | `/franchises/{fid}/top-stock-products` | | 200 |

## Diseño

Arquitectura del proyecto.

```
com.lgsoftworks.franchises
├── controller   recibe las peticiones HTTP y valida la entrada
├── service      reglas de negocio y transacciones
├── repository   acceso a datos con Spring Data JPA
├── model        entidades
├── dto          cuerpos de petición y respuesta
└── exception    errores y su traducción a HTTP
```