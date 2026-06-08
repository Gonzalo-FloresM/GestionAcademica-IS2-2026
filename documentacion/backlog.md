# Backlog del Proyecto

## Convenciones
- **Tipo**: feature / bug / investigation / management
- **Estimación**: T-Shirt sizing (XS, S, M, L, XL)
- **Prioridad**: Alta / Media / Baja

---

## Hito 1: Funcionalidades básicas (MVP)

| # | Tipo | Descripción | Estimación | Responsable | Prioridad |
|---|------|-------------|------------|-------------|-----------|
| 1 | feature | Login/logout con sesión HTTP y validación BCrypt | S | Equipo | Alta |
| 2 | feature | Dashboard por rol (ADMIN/PROFESSOR/STUDENT) con redirección | S | Equipo | Alta |
| 3 | feature | Registro de estudiantes (formulario web + endpoint API) | M | Equipo | Alta |
| 4 | feature | Creación de profesores (solo ADMIN) | M | Equipo | Alta |
| 5 | feature | CRUD de materias con asignación a profesor | M | Equipo | Alta |
| 6 | feature | Inscripción de estudiantes a materias | S | Equipo | Alta |
| 7 | feature | Visualización de materias cursadas (estudiante) | S | Equipo | Alta |
| 8 | feature | Visualización de materias dictadas (profesor) | S | Equipo | Alta |
| 9 | feature | Visualización de alumnos por materia (profesor) | M | Equipo | Alta |
| 10 | feature | Perfil de usuario con datos personales | S | Equipo | Media |

## Hito 2: Seguridad y robustez

| # | Tipo | Descripción | Estimación | Responsable | Prioridad |
|---|------|-------------|------------|-------------|-----------|
| 11 | bug | Control de acceso en rutas: verificar sesión y rol en cada endpoint | M | Equipo | Alta |
| 12 | bug | Fix `</body>` duplicado en login.mustache (líneas 70-71) | XS | Equipo | Alta |
| 13 | improvement | Reemplazar System.err.println por SLF4J logger | S | Equipo | Media |
| 14 | improvement | Manejo global de errores HTTP con Spark.exception() | S | Equipo | Media |
| 15 | feature | Timeout de sesión configurable | S | Equipo | Media |
| 16 | investigation | Evaluar necesidad de CSRF protection en formularios | XS | Equipo | Media |

## Hito 3: Calidad y testing

| # | Tipo | Descripción | Estimación | Responsable | Prioridad |
|---|------|-------------|------------|-------------|-----------|
| 17 | feature | Tests unitarios de DTOs (LoginRequest, CreateUserRequest, ApiResponse) | S | Equipo | Alta |
| 18 | feature | Tests de integración de servicios con base de datos SQLite | M | Equipo | Alta |
| 19 | improvement | Documentación: README.md con instrucciones de ejecución | S | Equipo | Media |

## Hito 4: Funcionalidades extendidas

| # | Tipo | Descripción | Estimación | Responsable | Prioridad |
|---|------|-------------|------------|-------------|-----------|
| 20 | feature | Edición de perfil de usuario | M | Equipo | Media |
| 21 | feature | Baja/desinscripción de materias (estudiante) | S | Equipo | Media |
| 22 | feature | Baja de materias (ADMIN) | S | Equipo | Media |
| 23 | feature | Sistema de notas: carga por profesor y consulta por estudiante | L | Equipo | Media |
| 24 | improvement | Rate limiting en endpoint de login | S | Equipo | Baja |

---

## Criterios de aceptación generales

Una tarea se considera **completa** cuando:
- [ ] El código compila sin errores ni warnings
- [ ] Tiene tests unitarios y/o de integración según corresponda
- [ ] Todos los tests pasan (`mvn test -Ptest`)
- [ ] La funcionalidad fue probada manualmente en navegador
- [ ] No introduce regresiones en funcionalidades existentes
- [ ] El código sigue el estilo y convenciones del proyecto

---

## Resumen de estimaciones

| Talle | Cantidad | Ejemplos |
|-------|----------|----------|
| XS | 2 | Fix HTML duplicado, evaluar CSRF |
| S | 11 | Login, dashboard, inscripción, tests DTO, timeout, rate limit |
| M | 8 | Registro estudiantes, crear profesor, CRUD materias, tests servicios, edición perfil |
| L | 1 | Sistema de notas |
| XL | 0 | — |
