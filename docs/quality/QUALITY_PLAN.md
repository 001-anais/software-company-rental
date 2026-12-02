# Plan de Calidad

> **Proyecto:** Plataforma de alquiler de alojamientos · **Equipo:** Software Company  
> **Responsable:** Anaís Chiquito Patiño (equipo de una persona)  
> **Estado:** versión inicial (Sesión 5). Este documento se actualiza al avanzar el proyecto.

Este plan define qué entendemos por calidad en el proyecto, qué está incompleto y qué acciones se hacen antes de automatizar las pruebas. Está pensado para priorizar trabajo, no para decorar.

---

## 1. Objetivos de calidad

Las cuatro cualidades que se priorizan ahora, y cómo se comprobará que se cumplen:

| Cualidad | Objetivo | Cómo se comprueba |
|---|---|---|
| **Fiabilidad** | Los flujos básicos funcionan sin errores y las entradas inválidas se controlan | Pruebas automáticas del registro (S6) y `.\mvnw.cmd verify` en `BUILD SUCCESS` |
| **Mantenibilidad** | Las capas siguen separadas (Controller → Service → Repository → Persistence) y los cambios son pequeños y entendibles | Revisión del `git diff` en cada PR; issues acotadas; documentación técnica al día |
| **Seguridad básica** | No hay credenciales en el repositorio y no se exponen datos innecesarios | Revisión de cada PR; `.gitignore` sin secretos ni `target/` versionado |
| **Usabilidad** | Los mensajes de error son claros y la demo se puede repetir | Mensajes visibles en pantalla; README con los pasos para construir y ejecutar |

### Flujo prioritario

**Registro de usuarios** (`/register`) es el primer flujo que debe ser fiable y el primero que se prueba automáticamente. Comportamiento que debe protegerse:

- Con datos válidos, el usuario se guarda y aparece en `/users`.
- Con campos vacíos, se muestra "Todos los campos son obligatorios" y no se guarda nada.
- Con un email ya registrado, se muestra "Ese correo ya está registrado" y no se crea un segundo usuario.

### Decisión de diseño que debe mantenerse

El listado de usuarios (`/users`) vive en su propio controlador, separado del registro (`/register`). No se mezclan.

---

## 2. Deuda técnica y aspectos pendientes

### Deuda técnica aceptada temporalmente

| Deuda | Consecuencia | Plan |
|---|---|---|
| CSS repetido entre `register.html` y `users.html` | Un cambio de estilo hay que hacerlo en varios sitios | Extraer a una hoja de estilos común cuando haya más plantillas |
| Solo existe una prueba automática (`contextLoads`) | Los flujos no están protegidos frente a regresiones | Diseñar y automatizar pruebas en la Sesión 6 (ver acciones) |
| Datos en memoria (H2): se pierden al detener la aplicación | La demo siempre empieza sin datos | Aceptable para el alcance actual; revisar si se pide persistencia en disco |

### Limitaciones conocidas

| Limitación | Explicación |
|---|---|
| No hay autenticación ni roles | `/users` es accesible a cualquiera que conozca la URL y muestra los emails. Está documentado en AI-01 y en la documentación técnica. Se resolverá solo si se crea una issue específica de login y roles. |
| El listado de usuarios no está paginado | Con muchos usuarios podría ser lento. Fuera de alcance por ahora. |

---

## 3. Acciones

### Antes de JUnit (Sesión 6)

- [ ] Completar `AGENTS.md` con la skill de revisión previa a la integración.
- [ ] README de la raíz completo (construir, ejecutar, URLs y consola H2).
- [ ] Project actualizado: estado real de HU-03, HU-04 y HU-05.
- [ ] Identificar la versión intermedia con un tag.

### Antes de automatizar

- [ ] Diseñar los casos de prueba del registro (válido, campos vacíos, email duplicado) y recogerlos en `TEST_PLAN.md`.
- [ ] Convertir esos casos en pruebas JUnit.
- [ ] Comprobar que cada prueba detecta el problema que dice proteger (verde → rojo → verde).

### Después

- [ ] Medir cobertura y calidad con las herramientas de las siguientes sesiones.
- [ ] Revisar y actualizar este plan y la deuda técnica.

**Responsable de todas las acciones:** Anaís Chiquito Patiño. Cada acción debe tener su issue en el Project para mantener la trazabilidad.

---

## 4. Criterios de revisión de una PR

Antes de integrar un cambio en `main` se comprueba que:

- [ ] Está vinculado a una issue y respeta su alcance.
- [ ] El diff es pequeño y se entiende; no hay archivos ajenos ni generados.
- [ ] `.\mvnw.cmd verify` termina en `BUILD SUCCESS`.
- [ ] La separación por capas se mantiene.
- [ ] No hay credenciales ni datos sensibles.
- [ ] La documentación afectada está actualizada.
- [ ] El uso de IA está declarado (`AI_USAGE.md` y, en los hitos, la ficha AI-01).
- [ ] Las limitaciones y la deuda nuevas quedan anotadas en este plan.

Como el equipo es de una sola persona, no hay revisor externo: la revisión es una autorrevisión con esta lista y el diff, y se indica así en cada PR.

---

## 5. Definition of Done progresiva

**Ya se exige:**

- Criterios de aceptación cumplidos.
- Cambio trazable (issue y PR).
- El código compila.
- Uso de IA declarado.
- Sin credenciales en el repositorio.

**Se exigirá desde la Sesión 6:** pruebas automatizadas para el comportamiento nuevo.

**Llegará en las Sesiones 7 y 8:** informes de pruebas con Maven, cobertura y análisis de calidad.