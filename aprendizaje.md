# Aprendizaje — Mini Tasks, sesiones 1 a 3

> Registro técnico de los cambios y de los ciclos TDD realizados. Debe ser revisado y comprendido por el alumnado antes de la entrega.

## Sesión 1 — Proyecto desde cero

- Se creó un proyecto Maven independiente con Java 25 y Spring Boot 4.0.5.
- Se inicializó un repositorio Git nuevo en `main`, sin fork ni historial heredado.
- Se añadió Maven Wrapper para reproducir los comandos sin instalar Maven globalmente.
- `MiniTasksApplicationTests.contextLoads` comprueba que Spring Boot puede arrancar el contexto.
- Commit: `75b2f82 feat: inicializar proyecto Mini Tasks`.

## Sesión 2 — V1 en memoria

### Cambios

- `SimpleTask` representa una tarea con `id`, `title` y `done`.
- `CreateTaskDTO` limita la entrada de creación al campo `title`; el cliente no decide el `id` ni el estado inicial.
- `TaskControllerV1` guarda tareas en una lista en memoria y genera ids con `AtomicLong`.
- Se añadieron pruebas MVC para `ping`, listado inicial, creación y aparición de una tarea creada en el listado.

### Ciclo de prueba

1. **Rojo:** se escribió `TaskControllerV1Test` antes del controlador. La ejecución falló en compilación porque `TaskControllerV1` no existía.
2. **Verde:** se añadieron el modelo, el DTO y el controlador mínimo. Las cuatro pruebas MVC pasaron, además del test de contexto.
3. **Resultado:** 5 pruebas verdes en ese checkpoint.

Commit: `9005415 feat: implementar contrato V1 en memoria`.

## Sesión 3 — Reconocimiento de V2

V2 mantiene una lista en memoria independiente de V1, pero cambia la forma de expresar las respuestas HTTP:

- `ResponseEntity.ok(...)` explicita el `200`.
- `ResponseEntity.created(location)` devuelve `201` y la cabecera `Location`.
- `ResponseEntity.notFound().build()` devuelve `404` sin cuerpo.
- `@Valid` activa `@NotBlank` en `CreateTaskDTO`; un título en blanco recibe `400`.

Las pruebas de V2 comprueban listado, creación con `Location`, consulta existente, consulta inexistente y validación. Estas pruebas describen el contrato; el ejercicio TDD nuevo es el GET de V1 descrito a continuación.

Commit: `586de10 feat: añadir contrato V2 con ResponseEntity`.

## Sesión 3 — TDD de `GET /v1/tasks/{id}`

### Ciclo 1: tarea existente

1. Se escribió primero `TaskControllerV1Test.getExistingTaskReturns200`.
2. El test crea una tarea y la consulta en el mismo método para no depender del estado de otras pruebas.
3. **Rojo observado:** `Status expected: <200> but was: <404>` y `No endpoint GET /v1/tasks/1`. La ruta todavía no existía.
4. Se añadió la implementación mínima que busca el id en la lista. El caso existente pasó a verde.

Comando utilizado:

```powershell
.\mvnw.cmd "-Dtest=TaskControllerV1Test#getExistingTaskReturns200" test
```

### Ciclo 2: tarea inexistente

1. Se añadió `TaskControllerV1Test.getMissingTaskReturns404`, que exige `404` y cuerpo vacío para `/v1/tasks/999`.
2. **Rojo observado:** `NoSuchElementException: No value present`. El primer `orElseThrow()` no traducía el `Optional` vacío a una respuesta HTTP.
3. Se cambió el método para devolver `ResponseEntity<SimpleTask>`: `map(ResponseEntity::ok)` resuelve el caso existente y `orElseGet(...notFound...)` resuelve el `404`.
4. **Verde:** la suite completa terminó con 12 pruebas, 0 fallos y 0 errores.

Commit: `e69130f feat: consultar tareas por id en V1`.

## Responsabilidades en este punto

- **DTO:** define los datos de entrada permitidos y su validación.
- **Modelo:** representa la tarea devuelta por la API.
- **Controlador:** gestiona rutas, parámetros, estado HTTP y almacenamiento temporal de esta fase.

Todavía no hay servicio, repositorio JPA, migraciones ni OpenAPI: corresponden a avances posteriores, no al cierre de la sesión 3.

## Verificación final

```powershell
.\mvnw.cmd test
```

Resultado: **Tests run: 12, Failures: 0, Errors: 0, Skipped: 0 — BUILD SUCCESS**.
