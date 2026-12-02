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
- Sesión 2: V1 en memoria y pruebas MVC.
- Sesión 3: V2 con `ResponseEntity` y nuevo GET por id en V1 mediante TDD.

Este checkpoint termina en la sesión 3. Todavía no incluye servicio, repositorio JPA, migraciones ni OpenAPI.

## Contrato HTTP

| Método | Ruta | Respuesta |
| --- | --- | --- |
| GET | `/v1/ping` | `200` y texto `pong` |
| GET | `/v1/tasks` | `200` y array JSON |
| POST | `/v1/tasks` | `201` y tarea con `done=false` |
| GET | `/v1/tasks/{id}` | `200` si existe; `404` sin cuerpo si no existe |
| GET | `/v2/tasks` | `200` y array JSON |
| POST | `/v2/tasks` | `201`, cabecera `Location` y tarea creada |
| GET | `/v2/tasks/{id}` | `200` si existe; `404` si no existe |

V2 valida que `title` no esté en blanco y responde `400` cuando no se cumple.

Ejemplo de cuerpo para crear una tarea:

```json
{
  "title": "Aprender Spring Boot"
}
```

## Pruebas

```powershell
.\mvnw.cmd test
```

Estado actual: **12 pruebas, 0 fallos y 0 errores**. Los ciclos rojo-verde del nuevo endpoint están registrados en `aprendizaje.md`.
