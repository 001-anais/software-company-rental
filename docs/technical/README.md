# Base técnica

Este documento recoge las decisiones técnicas relacionadas con la configuración base del proyecto y sirve como referencia para cualquier integrante del equipo.

---

# Objetivo

Disponer de una base técnica reproducible y comprensible para el desarrollo de la plataforma de alquiler de viviendas.

La configuración actual permite:

- Compilar el proyecto.
- Ejecutar pruebas.
- Verificar la aplicación.
- Ejecutar una instancia local de Spring Boot.
- Guardar y consultar datos en una base de datos en memoria.
- Mantener una estructura estándar para el desarrollo futuro.

---

# Tecnologías utilizadas

- Java 17
- Maven
- Spring Boot
- Spring Web
- Spring Data JPA (Hibernate)
- H2 (base de datos en memoria)
- Thymeleaf
- JUnit
- Git
- GitHub

---

# Arquitectura actual

El proyecto sigue una arquitectura por capas:

```text
Controller -> Service -> Repository -> Persistence
```

Las cuatro capas existen ya para las funcionalidades implementadas:

| Capa | Clases | Paquete |
|---|---|---|
| Controller | `HomeController`, `UserController`, `UserListController`, `PropertyController` | `es.uclm.rentalplatform.web` |
| Service | `UserService`, `PropertyService` | `es.uclm.rentalplatform.service` |
| Repository | `UserRepository`, `PropertyRepository` | `es.uclm.rentalplatform.repository` |
| Persistence (entidades) | `User`, `Property` | `es.uclm.rentalplatform.domain` |

Los controladores no contienen lógica de acceso a datos: delegan en los servicios, y los servicios usan los repositorios de Spring Data JPA.

---

# Modelo de datos

Las entidades se guardan en la base de datos H2 y sus tablas las genera Hibernate a partir de las clases.

| Entidad | Tabla | Campos |
|---|---|---|
| `User` | `users` | `id`, `name`, `email` (único) |
| `Property` | `properties` | `id`, `title`, `city` |

Todos los campos son obligatorios.

---

# Funcionalidades actuales

| Ruta | Controlador | Descripción |
|---|---|---|
| `/` | `HomeController` | Página de inicio |
| `/register` | `UserController` | Registro de usuarios, con validación de campos obligatorios y de email duplicado |
| `/users` | `UserListController` | Listado de usuarios registrados (HU-03), con ID, nombre y email; muestra un mensaje si no hay ninguno |
| `/properties` | `PropertyController` | Alta y consulta persistente de inmuebles |

---

# Configuración de la base de datos

La configuración está en `src/main/resources/application.properties`:

- Base de datos H2 en memoria (`jdbc:h2:mem:rentaldb`).
- Las tablas se crean al arrancar (`spring.jpa.hibernate.ddl-auto=update`).
- Se muestran las consultas SQL en la consola (`spring.jpa.show-sql=true`).
- Consola de H2 disponible en `/h2-console` con la aplicación en marcha.

Al ser una base de datos en memoria, **los datos se pierden cada vez que se detiene la aplicación**.

---

# Limitaciones conocidas

- No hay autenticación ni roles: cualquier persona que conozca la URL puede abrir `/users`, que muestra los correos de los usuarios.
- Los datos no se conservan entre ejecuciones (base de datos en memoria).
- El listado de usuarios no está paginado.
- Solo existe una prueba automatizada (`contextLoads`); las pruebas de las funcionalidades están pendientes.