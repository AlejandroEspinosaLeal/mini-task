# Declaración de uso de IA

## 1. Resumen

| Campo | Respuesta |
|---|---|
| Ejercicio/Proyecto | Mini Spring Boot Tasks — sesiones 1, 2 y 3 |
| Alumno/a | Alejandro Espinosa Leal |
| Fecha | 2026-12-02 |
| ¿Se ha usado IA? | Sí |
| Herramientas | OpenCode con el modelo Kimi K3.1 Pro |
| Ámbitos de uso | IA como asistente en cuatro tareas concretas: diseño inicial, código y pruebas, depuración y documentación. Resultados verificados mediante pruebas automatizadas |

## 2. Registro de usos materiales

| # | Herramienta y propósito | Resultado usado, modificado o rechazado | Verificación realizada y evidencia | Fuentes o criterio de contraste | Archivo, decisión o prueba afectada |
|---|---|---|---|---|---|
| 1 | OpenCode/Kimi: interpretar el alcance de las sesiones 1-3 | Se usó el contrato actual V1/V2 y el requisito del nuevo GET de V1. Se descartó adelantar servicio, repositorio JPA, Flyway y OpenAPI | Comparación del enunciado, la rúbrica y el apartado 10 de la sesión 3 | Documentación local de `dwes`; la sesión 3 especifica memoria, campo `done` y dos ciclos TDD | `README.md`, `aprendizaje.md`, `autoria.md` |
| 2 | OpenCode/Kimi: crear la base Maven y los contratos V1/V2 | Se incorporaron estructura, modelo, DTO, controladores y pruebas; se adaptó el código a un proyecto nuevo y a los nombres del proyecto | `.\mvnw.cmd test`: 5 pruebas verdes tras V1 y 10 tras V2 | Contrato descrito en la documentación local y resultados reales de Maven | `pom.xml`, `SimpleTask.java`, `CreateTaskDTO.java`, `TaskControllerV1.java`, `TaskControllerV2.java` y sus tests |
| 3 | OpenCode/Kimi: aplicar TDD al nuevo `GET /v1/tasks/{id}` | Se incorporaron los tests antes que el código; primero una implementación mínima y después `ResponseEntity` para traducir el Optional vacío a `404` | Rojo existente: esperaba 200 y recibió 404. Rojo inexistente: `NoSuchElementException`. Verde final: 12 pruebas, 0 fallos y 0 errores | Los fallos guiaron cada cambio; la suite completa evitó regresiones | `TaskControllerV1Test.java`, `TaskControllerV1.java`, `aprendizaje.md` |
| 4 | OpenCode/Kimi: preparar evidencias y documentación | Se incorporó un registro factual de comandos, fallos, commits y verificación; los datos personales y la firma quedan pendientes | Revisión contra el historial Git y la plantilla local | `00-recursos-comunes/plantillas/plantilla-declaracion-uso-ia.md` | `aprendizaje.md`, `autoria.md`, `declaracion-uso-ia.md` |

## 3. Explicación y defensa

- **Problema:** partir de un repositorio vacío y completar únicamente las sesiones 1-3 sin confundirlas con el ejercicio JPA posterior.
- **Criterio de aceptación:** conservar las rutas `/v1/tasks` y `/v2/tasks`, el campo `done`, los códigos HTTP y las pruebas indicados por la documentación local.
- **Decisiones:** no se copió el proyecto completo ni su historial. V1 y V2 usan listas independientes en memoria. En el nuevo GET se eligió `ResponseEntity` para expresar tanto el `200` como el `404` sin añadir un handler genérico.
- **Comprobación:** cada capacidad nueva de V1 tuvo un fallo anterior documentado; después se ejecutó la suite completa con Maven Wrapper.
- **Preparación para la defensa:** el alumnado debe poder explicar por qué el POST y el GET del caso existente están en el mismo test, qué función cumple `Optional`, qué aporta `ResponseEntity` y por qué V2 devuelve `Location`.

## 4. Revisión y declaración del alumnado

Antes de entregar, el alumnado debe revisar este documento y marcar las afirmaciones solo después de comprobarlas:

- [ ] He registrado el uso material de IA.
- [ ] He verificado y comprendo cualquier resultado incorporado.
- [ ] Puedo localizar, explicar y defender las decisiones, el código y las pruebas afectados.
- [ ] No he introducido secretos ni datos privados del proyecto en las consultas a IA.

**Firma:** PENDIENTE DE REVISIÓN Y FIRMA POR EL ALUMNADO.
