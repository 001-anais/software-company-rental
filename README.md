# Software Company Rental Platform

Proyecto de laboratorio para la asignatura Ingeniería del Software II (curso 2026-2027).

## Descripción

Desarrollo de una plataforma de alquiler de viviendas inspirada en sistemas como Airbnb, siguiendo un proceso iterativo e incremental de ingeniería del software.

El proyecto se desarrolla como parte del laboratorio de Ingeniería del Software II, aplicando técnicas de gestión de proyectos, control de versiones, trazabilidad, pruebas, calidad de software y uso supervisado de inteligencia artificial.

## Equipo

### Empresa

Software Company

### Integrante

- Anaís Chiquito Patiño (portavoz del equipo)

El equipo está formado por una sola persona, que asume todas las responsabilidades del proyecto: gestión de configuración, requisitos y backlog, desarrollo, pruebas y calidad. Por este motivo no existe un revisor externo en las Pull Requests, y cada una se autorrevisa y se indica así en su descripción.

## Objetivo

Desarrollar una plataforma que permita:

- Registro de usuarios.
- Publicación de inmuebles.
- Gestión de disponibilidad.
- Búsqueda de alojamientos.
- Creación y gestión de reservas.
- Simulación de pagos.

## Metodología de trabajo

El proyecto sigue un proceso iterativo e incremental basado en:

- Product Backlog.
- Historias de usuario.
- Issues de GitHub y Project Board.
- Iteraciones planificadas.
- Revisión de cambios mediante Pull Requests.
- Uso supervisado de herramientas de IA.

## Estado del proyecto

### Sprint 0 - Preparación y planificación (completado)

- Creación del repositorio GitHub y del Project Board.
- Definición del Product Backlog y de las historias de usuario.
- Generación del proyecto Maven/Spring Boot y de su estructura base.
- Creación de la documentación base.

### Primer incremento persistente (completado)

- Registro de usuarios con validación de campos y de correo duplicado (`/register`).
- Listado de usuarios registrados (`/users`), implementado como Hito 1 de IA agéntica (HU-03).
- Alta y consulta persistente de inmuebles (`/properties`).
- Persistencia con Spring Data JPA y H2.

### Pendiente

- Pruebas automatizadas con JUnit.
- Medición de cobertura y análisis de calidad.
- Resto de funcionalidades del backlog (publicar inmueble, disponibilidad, búsqueda, reservas y pagos simulados).

## Documentación

- `README.md`: este documento.
- `AGENTS.md`: instrucciones y skills para el agente de IA.
- `AI_USAGE.md`: registro del uso de IA.
- `docs/technical/README.md`: base técnica, arquitectura, modelo de datos y rutas.
- `docs/ai/AI-01-hito-funcional.md`: ficha del Hito 1 de IA agéntica.
- `docs/quality/QUALITY_PLAN.md`: plan de calidad, deuda técnica y limitaciones.

## Tecnologías utilizadas

- Java 17
- Maven
- Spring Boot
- Spring Data JPA
- H2 (base de datos en memoria)
- Thymeleaf
- JUnit
- Git y GitHub

## Dependencias principales

### Spring Web

Permite desarrollar aplicaciones web utilizando Spring MVC, controladores y gestión de peticiones HTTP.

### Thymeleaf

Motor de plantillas utilizado para generar vistas HTML.

### Spring Data JPA

Capa de acceso a datos basada en repositorios para guardar y consultar las entidades.

### H2

Base de datos en memoria utilizada durante el desarrollo.

## Construcción y ejecución

### Requisitos

- Java 17

Los comandos se muestran para Windows con PowerShell. En Linux o macOS, usa `./mvnw` en lugar de `.\mvnw.cmd`.

### Limpiar el proyecto

```powershell
.\mvnw.cmd clean
```

### Compilar, ejecutar las pruebas y verificar

```powershell
.\mvnw.cmd verify
```

El resultado esperado es `BUILD SUCCESS`.

### Ejecutar la aplicación

```powershell
.\mvnw.cmd spring-boot:run
```

Con la aplicación en marcha, estas son las URLs útiles:

| URL | Descripción |
|---|---|
| http://localhost:8080/ | Página de inicio |
| http://localhost:8080/register | Registro de usuarios |
| http://localhost:8080/users | Listado de usuarios registrados |
| http://localhost:8080/properties | Alta y consulta de inmuebles |
| http://localhost:8080/h2-console | Consola de la base de datos H2 |

### Consola H2

Para consultar los datos guardados, abre la consola H2 con la aplicación en marcha e introduce:

- **JDBC URL:** `jdbc:h2:mem:rentaldb`
- **Usuario:** `sa`
- **Contraseña:** vacía

Por ejemplo, `SELECT * FROM USERS;` muestra los usuarios registrados. La base de datos es en memoria, así que los datos se pierden al detener la aplicación.

## Uso de IA

El uso de herramientas de IA se registra en `AI_USAGE.md`. El Hito 1 está documentado con detalle en `docs/ai/AI-01-hito-funcional.md`.

## Limitaciones conocidas

- No hay autenticación ni roles: `/users` es accesible a cualquiera y muestra los correos.
- Los datos no se conservan entre ejecuciones.
- Solo existe una prueba automatizada (`contextLoads`); las pruebas de las funcionalidades están pendientes.

El detalle y la deuda técnica están en `docs/quality/QUALITY_PLAN.md`.