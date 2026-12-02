# Mini Tasks

API REST de tareas desarrollada de forma incremental con Spring Boot, Java y pruebas automatizadas.

## Requisitos

- Java 25
- Maven Wrapper incluido (no hace falta instalar Maven)

## Comandos

En Windows, desde la raíz del proyecto:

```powershell
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

## Avance

- Sesión 1: proyecto inicial y contexto de Spring Boot.
- Sesión 2: V1 en memoria con `GET /v1/ping`, `GET /v1/tasks` y `POST /v1/tasks`.

## Contrato V1

| Método | Ruta | Respuesta |
| --- | --- | --- |
| GET | `/v1/ping` | `200` y texto `pong` |
| GET | `/v1/tasks` | `200` y array JSON |
| POST | `/v1/tasks` | `201` y tarea con `id`, `title` y `done=false` |

Ejemplo de cuerpo para crear una tarea:

```json
{
  "title": "Aprender Spring Boot"
}
```
