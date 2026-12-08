# Plan de pruebas

> **Proyecto:** Plataforma de alquiler de alojamientos · **Equipo:** Software Company  
> **Responsable:** Anaís Chiquito Patiño  
> **Estado:** versión inicial (Sesión 6). Se actualiza cuando se añaden pruebas.

Este plan recoge qué comportamiento protege el proyecto con pruebas automáticas, con qué casos y qué queda pendiente. Las pruebas protegen comportamiento, no buscan subir cobertura.

---

## 1. Flujo prioritario

**Registro de usuarios** (`UserService.register`), por tres motivos:

- Es una regla de negocio (campos obligatorios y correo único).
- Es propensa a fallo: dos validaciones y una consulta a la base de datos.
- Es el primer flujo marcado como prioritario en el Plan de Calidad (`docs/quality/QUALITY_PLAN.md`).

### Criterios protegidos

- Con datos válidos, el usuario se guarda.
- Con nombre o correo vacíos se rechaza el registro con "Todos los campos son obligatorios" y no se guarda nada.
- Con un correo ya registrado se rechaza con "Ese correo ya está registrado" y no se guarda nada.

### Tipo de prueba

Pruebas **unitarias de servicio**: `UserService` se prueba aislado, con un repositorio simulado (Mockito). Son rápidas, y si fallan señalan la regla concreta que se ha roto.

---

## 2. Casos de prueba

Diseñados con particiones, valores límite y defecto detectable.

| ID | Caso | Precondición | Entrada | Resultado esperado | Criterio protegido | Defecto que detecta |
|---|---|---|---|---|---|---|
| RU-01 | Registro válido | El correo no existe | `Ana`, `ana@example.com` | Se guarda el usuario y se devuelve con esos datos | Se guarda con datos válidos | `register` no guarda |
| RU-02 | Nombre vacío | — | ``, `ana@example.com` | `IllegalArgumentException` con "Todos los campos son obligatorios"; no se llama a `save` | Campos obligatorios | Se elimina la validación del nombre |
| RU-03 | Correo vacío | — | `Ana`, `` | El mismo error; no se llama a `save` | Campos obligatorios | Se elimina la validación del correo |
| RU-04 | Correo duplicado | El correo ya existe | `Ana`, `ana@example.com` | `IllegalArgumentException` con "Ese correo ya está registrado"; no se llama a `save` | Correo único | Se elimina la comprobación de duplicados |
| RU-05a | Límite: nombre nulo | — | `null`, `ana@example.com` | El error de campos obligatorios; no se llama a `save` | Campos obligatorios | Fallo con `null` (NullPointerException) |
| RU-05b | Límite: correo solo con espacios | — | `Ana`, `"   "` | El error de campos obligatorios; no se llama a `save` | Campos obligatorios | Se acepta un valor en blanco |

Datos de prueba: valores fijos y legibles, sin dependencias del entorno.

---

## 3. Pruebas implementadas

Clase `src/test/java/es/uclm/rentalplatform/service/UserServiceTest.java`:

| Caso | Método de prueba |
|---|---|
| RU-01 | `shouldSaveUserWhenDataIsValidAndEmailIsNew` |
| RU-02 | `shouldRejectUserWhenNameIsBlank` |
| RU-03 | `shouldRejectUserWhenEmailIsBlank` |
| RU-04 | `shouldRejectUserWhenEmailIsAlreadyRegistered` |
| RU-05a | `shouldRejectUserWhenNameIsNull` |
| RU-05b | `shouldRejectUserWhenEmailIsOnlySpaces` |

Ejecución:

```powershell
.\mvnw.cmd verify
```

---

## 4. Pendientes justificados

| Pendiente | Justificación |
|---|---|
| Correos que solo difieren en mayúsculas | La issue no define si deben considerarse iguales; sin criterio claro, la prueba sería débil |
| Pruebas de repositorio (restricción `unique` en base de datos) | Más pesadas; el servicio ya comprueba duplicados antes de guardar |
| Pruebas web de `/register` y `/users` | Más integración; se amplían cuando las pruebas de servicio estén estables |
| Pruebas de inmuebles (`/properties`) | Segundo flujo, tras el registro |

---

## 5. Limitaciones

- Las pruebas unitarias usan un repositorio simulado: no comprueban la base de datos real ni sus restricciones.
- Solo se prueba el servicio de usuarios; el resto del proyecto solo tiene la prueba de arranque (`contextLoads`).