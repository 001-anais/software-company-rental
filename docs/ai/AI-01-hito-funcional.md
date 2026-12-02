# AI-01 — Hito 1 · Implementación de una issue funcional

> **Ingeniería del Software II · Laboratorio 2026-2027**
>
> Esta ficha documenta la ejecución del **Hito 1 de IA agéntica**.
>
> El objetivo es dejar evidencia de cómo el equipo utiliza un agente para apoyar la implementación de una issue funcional, qué revisa o modifica antes de aceptar la propuesta y cómo verifica el resultado.

---

## 1. Identificación

- **Equipo / empresa:** Software Company  
- **Integrantes:** Anaís Chiquito Patiño (equipo de una sola persona)  
- **Repositorio:** https://github.com/001-anais/software-company-rental  
- **Issue relacionada:** #3  
- **Historia de usuario:** HU-03 Consultar usuarios registrados  
- **Rama de trabajo:** `feat/3-users-list`  
- **Responsable principal del Hito 1:** Anaís Chiquito Patiño  
- **Participantes y contribución de cada uno:** Anaís Chiquito Patiño realizó todo el trabajo: plan humano, uso del agente, revisión del plan y del código, verificación y Pull Request.  

---

## 2. Alcance de la issue

### Objetivo

Permitir consultar la información básica de los usuarios registrados en la plataforma. El listado debe mostrar los usuarios almacenados, distinguirlos claramente entre sí e informar de que no hay usuarios cuando la lista esté vacía. Se implementa como una pantalla propia (`/users`), separada del formulario de registro.

### Criterios de aceptación relevantes

- [x] El administrador puede acceder al listado de usuarios registrados.
- [x] Se muestran los usuarios existentes en el sistema.
- [x] La información mostrada corresponde a los usuarios almacenados.
- [x] El listado permite distinguir de forma clara a cada usuario.
- [x] Los datos sensibles o innecesarios no se muestran públicamente.
- [x] Si no existen usuarios, el sistema informa de que no hay usuarios registrados.

### Fuera de alcance

- Login, autenticación y roles (por tanto, el acceso de "administrador" no puede restringirse todavía).
- Paginación y rendimiento con muchos usuarios.
- Cualquier cambio en otras funcionalidades.

---

## 3. Plan humano previo

> Completado antes de pedir al agente que proponga su solución. Las tres decisiones de diseño (ruta propia `/users`, datos mostrados y login fuera de alcance) las tomó el responsable del hito. La redacción del borrador de pasos se hizo con apoyo de Claude, como se declara en `AI_USAGE.md`.

### Plan inicial del equipo

1. Añadir una ruta `GET /users`, separada de `/register`.
2. Obtener todos los usuarios desde `UserService` y `UserRepository` (comprobar si `findAll` ya existe).
3. Crear una plantilla `users.html` con ID, nombre y email.
4. Mostrar el mensaje "No hay usuarios registrados" cuando la lista esté vacía.
5. Quitar la tabla de `register.html` y enlazar a `/users`.

### Archivos o capas que se prevé modificar

- `UserController` (capa de controlador)
- `templates/users.html` (nueva vista)
- `templates/register.html` (retirar la tabla y añadir un enlace)

### Dependencias, supuestos o dudas

- "Administrador" sin login ni roles: se asume sin autenticación y se anota como limitación.
- El rendimiento con muchos usuarios queda fuera de alcance.
- Duda abierta: si el email debe considerarse dato sensible.

### Cómo se comprobará que funciona

- `.\mvnw.cmd verify` con `BUILD SUCCESS`.
- Registrar un usuario y verlo en `/users`.
- Abrir `/users` con la base vacía y comprobar el mensaje.
- Contrastar los datos con la consola H2.

---

## 4. Contexto y propuesta del agente

### Contexto proporcionado

- [x] Repositorio abierto
- [x] Rama correcta
- [x] `AGENTS.md` y skills aplicables
- [x] Issue y criterios de aceptación
- [x] Código existente relevante
- [x] Estructura Maven / Spring Boot
- [ ] Otro:  

**Herramienta / agente:** Codex  
**Entorno:** Extensión de Codex (ChatGPT) en Visual Studio Code  
**Modelo, si procede:** No registrado  

> **Nota de proceso:** antes de este prompt se pidió a Codex que revisara el borrador del plan humano. Esa respuesta no se tomó como plan independiente: se pidió después un plan desde cero con el prompt siguiente, y es ese el que se analiza en la sección 5.

### Prompt principal

```text
Lee AGENTS.md y respeta sus reglas.

Quiero implementar la issue HU-03 "Consultar usuarios registrados" en este repositorio (Spring Boot, Maven, JPA con H2, Thymeleaf).

Historia de usuario:
Como administrador, quiero consultar los usuarios registrados para poder conocer y gestionar las cuentas existentes en la plataforma.

Descripción:
El sistema debe permitir consultar la información básica de los usuarios registrados. La información mostrada debe corresponder únicamente a los datos que sea necesario visualizar y gestionar.

Criterios de aceptación:
1. El administrador puede acceder al listado de usuarios registrados.
2. Se muestran los usuarios existentes en el sistema.
3. La información mostrada corresponde a los usuarios almacenados.
4. El listado permite distinguir de forma clara a cada usuario.
5. Los datos sensibles o innecesarios no se muestran públicamente.
6. Si no existen usuarios, el sistema informa de que no hay usuarios registrados.

Fuera de alcance: login, autenticación, roles, paginación y cualquier cambio en otras funcionalidades.

Por ahora NO modifiques ningún archivo y NO ejecutes cambios. Quiero solo un plan:
1. Qué existe ya en el código que sea relevante para esta issue.
2. Qué archivos modificarías o crearías, y por qué.
3. Los pasos en orden.
4. Riesgos o dudas que veas, incluido lo relativo a datos sensibles y acceso.
5. Cómo verificarías que funciona.

No empieces a implementar hasta que yo apruebe el plan.
```

### Plan propuesto por el agente

1. Añadir en `UserController` una ruta GET específica que obtenga los usuarios con `UserService.findAll()` y los pase al modelo.
2. Crear la plantilla del listado con una tabla que identifique cada registro y muestre solo los campos seleccionados.
3. Mostrar un mensaje explícito si la lista está vacía.
4. Opcionalmente, añadir un enlace desde la pantalla de registro al listado.
5. Revisar los cambios frente a los seis criterios y mantener intacto el flujo de registro.

**Archivos o componentes propuestos:**

- Modificar `UserController.java`
- Crear `users.html`
- Opcionalmente, modificar `register.html`

El agente indicó además que no era necesario tocar `User`, `UserRepository` ni `UserService`, y señaló como riesgos que sin autenticación la ruta no puede limitarse a administradores y que el email es un dato personal.

---

## 5. Revisión humana del plan

| Propuesta del agente | Decisión | Justificación |
|---|---|---|
| Añadir la ruta GET en `UserController` | **Modificada** | La clase tiene `@RequestMapping("/register")`, así que `/users` no puede vivir ahí sin alterar el flujo de registro. Se crea un controlador nuevo, `UserListController`. |
| Crear `users.html` con ID, nombre y email y mensaje si la lista está vacía | **Aceptada** | Cubre los criterios 2, 4 y 6 y reutiliza `UserService.findAll()` sin cambios. |
| Enlace en `register.html` hacia el listado | **Aceptada** | Permite llegar al listado desde la interfaz existente. |
| No tocar `User`, `UserRepository` ni `UserService` | **Aceptada** | Ya contienen los datos y la consulta necesaria. |
| No indica qué hacer con la tabla de `register.html` | **Modificada** | Como el listado queda separado, se elimina la tabla y el código que quedaba sin uso en `UserController`. |
| Dejar abierta la duda sobre mostrar el email | **Decisión humana** | Se mantienen ID, nombre y email. Queda documentado como limitación: sin autenticación, cualquiera con la URL ve los emails. |

### Cambios solicitados antes de implementar

- Crear `UserListController` en lugar de añadir la ruta a `UserController`.
- Eliminar la tabla de `register.html` y los atributos `users` que dejaban de usarse en `UserController`.

### Plan final aprobado

1. Crear `UserListController` con `GET /users`, que usa `UserService.findAll()` y devuelve la vista `users`.
2. Crear `templates/users.html` con ID, nombre y email, y el mensaje "No hay usuarios registrados" si la lista está vacía.
3. En `register.html`, quitar la tabla de usuarios y añadir un enlace a `/users`.
4. En `UserController`, eliminar los `model.addAttribute("users", ...)` sin uso, sin tocar el resto del flujo.
5. No modificar `User`, `UserRepository` ni `UserService`; no añadir login, roles, paginación ni dependencias.

---

## 6. Implementación y revisión del código

### Cambios principales

| Archivo / componente | Cambio realizado | Motivo |
|---|---|---|
| `web/UserListController.java` (nuevo) | `GET /users`: carga los usuarios con `UserService.findAll()` y devuelve la vista `users` | Listado separado del registro |
| `templates/users.html` (nuevo) | Tabla con ID, nombre y email; mensaje si no hay usuarios; enlace de vuelta al registro | Criterios 2, 4 y 6 |
| `templates/register.html` | Se elimina la tabla y su CSS; se añade enlace a `/users` | El listado deja de estar en el registro |
| `web/UserController.java` | Se eliminan los `model.addAttribute("users", ...)` sin uso | Evitar código muerto; el flujo de registro y sus validaciones se mantienen |

### Revisión humana

- [x] Los cambios pertenecen a la issue.
- [x] No se ha ampliado innecesariamente el alcance.
- [x] La separación por capas se mantiene.
- [x] La lógica de negocio no se concentra en el controlador.
- [x] Las entidades y relaciones JPA se pueden justificar, si procede (no se han modificado).
- [x] Las validaciones y errores son controlados (se conservan las del registro y se añade el caso de lista vacía).
- [x] No se han añadido archivos temporales o ajenos al commit.
- [x] El equipo comprende los cambios realizados. *(marcar solo cuando sea cierto)*

### Problemas o carencias detectados

| Problema | Corrección / decisión |
|---|---|
| El plan situaba `/users` en `UserController`, que tiene el prefijo `/register` | Se creó `UserListController` |
| Sin autenticación, `/users` es accesible a cualquiera y muestra emails | Limitación conocida; login y roles quedan para otra issue |
| Un archivo de prompt suelto y la carpeta `target/` aparecían como cambios en git | Se excluyeron del commit; `target/` se retiró del repositorio en una PR aparte |
| `users.html` repite parte del CSS de `register.html` | Deuda técnica anotada, no se corrige en esta issue |

---

## 7. Verificación

### Build

```powershell
.\mvnw.cmd verify
```

- [x] `BUILD SUCCESS`
- [ ] Fallo

**Observaciones:** Se ejecutó 1 prueba (`contextLoads`), sin fallos. Todavía no existen pruebas específicas de esta funcionalidad.

### Ejecución de la funcionalidad

```powershell
.\mvnw.cmd spring-boot:run
```

- [x] La aplicación arranca correctamente.
- [x] La funcionalidad puede ejecutarse desde la interfaz o endpoint previsto (`/users` y `/register`).

### Comprobación funcional

**Caso válido**

- **Entrada / acción:** Registrar un usuario en `/register` y abrir `/users`.
- **Resultado esperado:** El usuario aparece con su ID, nombre y email.
- **Resultado obtenido:** El usuario registrado aparece en el listado con su ID, nombre y email.

**Caso inválido o error controlado**

- **Entrada / acción:** Registrar de nuevo un usuario con un email ya existente.
- **Resultado esperado:** Se rechaza el registro y se muestra el error "Ese correo ya está registrado".
- **Resultado obtenido:** Se muestra el error de correo duplicado.

**Caso adicional: lista vacía (criterio 6)**

- **Entrada / acción:** Abrir `/users` recién arrancada la aplicación, sin usuarios.
- **Resultado esperado:** Se muestra "No hay usuarios registrados".
- **Resultado obtenido:** Se muestra el mensaje.

### Persistencia, si procede

- **Qué se comprobó:** Que los usuarios mostrados en `/users` coinciden con los de la tabla `USERS` en la consola H2 (`jdbc:h2:mem:rentaldb`).
- **Resultado:** Los datos de la tabla coinciden con los que muestra `/users`.

### Revisión final del cambio

```powershell
git status
git diff
```

- [x] Solo aparecen cambios relacionados con la issue.
- [x] El equipo ha revisado y comprende el diff. 
- [x] No hay archivos generados, temporales o ajenos en el commit.

---

## 8. Evidencias

| Evidencia | Captura / enlace |
|---|---|
| Plan propuesto por el agente | Transcrito en la sección 4 |
| Revisión / cambio humano relevante | Tabla de la sección 5 y problemas detectados en la sección 6 |
| Funcionalidad ejecutada | Resultados descritos en la sección 7 |
| Verificación / persistencia, si procede | Resultados descritos en la sección 7 (`verify` y consola H2) |
| Pull Request | https://github.com/001-anais/software-company-rental/pull/18 |

---

## 9. Pull Request y cierre

- **PR:** https://github.com/001-anais/software-company-rental/pull/18
- **Issue vinculada:** #3  
- **Revisor/a:** Ninguno. El equipo está formado por una sola persona, así que la PR se autorrevisó con `git diff` y la lista de la sección 6, y se verificó con `verify` y pruebas manuales. Se reconoce como limitación del proceso.  
- **Estado:** Integrada  

### Revisión de la PR

- [x] Alcance correcto.
- [x] Diseño y separación por capas revisados.
- [x] Build correcto.
- [x] Persistencia y validaciones revisadas, si procede.
- [x] Documentación actualizada.
- [x] Uso de IA declarado.
- [x] Deuda técnica, limitaciones o cuestiones pendientes identificadas.

### Observaciones del revisor

- Sin revisor externo (equipo de una persona).
- Limitación pendiente: sin autenticación ni roles, `/users` es accesible a cualquiera.

---

## 10. Conclusión y defensa

### Conclusión

- **Qué aportó el agente:** Un análisis correcto de lo que ya existía (`findAll()` en servicio y repositorio, la tabla en `register.html`), una propuesta de plan y la implementación de los cambios aprobados.
- **Qué tuvo que revisar o corregir el equipo:** La ubicación de la ruta, la tabla de `register.html` que el plan no decía qué hacer con ella, y el código que quedaba sin uso.
- **Qué propuesta no debía aceptarse directamente:** Añadir `GET /users` dentro de `UserController`, porque esa clase tiene el prefijo `/register`.
- **Qué decisión humana fue más importante:** Separar el listado en un controlador propio y dejar login y roles fuera de alcance, documentando la limitación de acceso.
- **Cómo se verificó:** `verify` con `BUILD SUCCESS`, revisión del diff, pruebas manuales y contraste con la consola H2.

### Estado final

- [x] Issue implementada.
- [x] Build correcto.
- [x] Funcionalidad verificada.
- [x] Persistencia comprobada, si procede.
- [x] Diff revisado.
- [x] Evidencias completadas.
- [x] PR revisable.
- [x] Documentación actualizada cuando corresponde.

### Resumen breve para defensa

**Issue:** HU-03 Consultar usuarios registrados.  
**Qué hizo el agente:** Analizó el código, propuso el plan e implementó el listado en `/users` con su vista.  
**Qué modificó o rechazó el equipo:** Rechazó poner la ruta en `UserController` por el prefijo `/register`, creó un controlador propio y retiró la tabla del registro.  
**Cómo se verificó:** Build, pruebas manuales, consola H2 y revisión del diff.  
**Conclusión:** El agente acelera la implementación, pero la decisión de diseño y la verificación las tomó el equipo.

---

### Regla final

> **La IA puede proponer e implementar cambios, pero no puede aprobar su propio trabajo.**
>
> El equipo es responsable de comprender, revisar, verificar y justificar todo lo que se integra en el proyecto.