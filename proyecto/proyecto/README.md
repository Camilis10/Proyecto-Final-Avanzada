# Sistema de Triage y Gestión de Solicitudes Académicas

## Descripción
Este proyecto implementa un backend funcional para la gestión de solicitudes académicas utilizando Arquitectura Hexagonal, Spring Boot, JPA y Seguridad con JWT.

## Arquitectura
Se sigue un modelo de Capas Limpias:
- **Domain:** Entidades de negocio, Objetos de Valor y Puertos (Interfaces).
- **Application:** Casos de Uso (Lógica de orquestación).
- **Infrastructure:** Adaptadores de persistencia (JPA), Controladores REST, Seguridad (JWT) y Configuración.

## Endpoints Principales
### Autenticación
- `POST /api/auth/login`: Iniciar sesión para obtener el token JWT.

### Solicitudes
- `POST /api/solicitudes`: Crear nueva solicitud (Requiere ROLE_ESTUDIANTE).
- `GET /api/solicitudes/{id}`: Obtener detalle.
- `GET /api/solicitudes`: Listar con filtros y paginación.
- `PUT /api/solicitudes/{id}/clasificar`: Asignar prioridad (Requiere ROLE_ADMIN).
- `PATCH /api/solicitudes/{id}/responsable`: Asignar un profesor responsable.

## Credenciales de Prueba (Seed Data)
| Usuario | Email | Password | Rol |
|---------|-------|----------|-----|
| Administrador | admin@triage.com | admin123 | ADMINISTRADOR |
| Profesor | profesor@triage.com | profesor123 | PROFESOR |
| Estudiante | estudiante@triage.com | estudiante123 | ESTUDIANTE |

## Base de Datos (H2)
- **URL Consola:** `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:triagedb`
- **User:** `sa`
- **Password:** (vacío)

## Documentación API
- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **OpenAPI Spec:** `http://localhost:8080/v3/api-docs`
