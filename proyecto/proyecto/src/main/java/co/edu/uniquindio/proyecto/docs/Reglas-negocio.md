# Reglas de Negocio - Sistema de Gestión de Solicitudes Académicas

Este documento detalla las reglas de integridad y lógica de negocio implementadas en el dominio del sistema (Entidades y Value Objects).

## 1. Reglas de la Solicitud (Agregado Raíz)

### Registro e Integridad
- **Campos Obligatorios:** El ID (CodigoSolicitud), el Tipo, la Descripción, el Canal y el Solicitante son obligatorios para crear una solicitud.
- **Descripción:** La descripción debe ser detallada, con una longitud mínima de **20 caracteres** y máxima de **1000**.
- **Estado Inicial:** Toda solicitud nueva nace en estado `REGISTRADA` y con una fecha de creación automática.
- **Trazabilidad:** Cada cambio de estado o acción relevante debe generar un `EventoHistorial` indicando la fecha, descripción de la acción y el usuario que la ejecutó (actor).

### Flujo de Estados y Clasificación
- **Clasificación:** Solo se puede clasificar una solicitud si está en estado `REGISTRADA`. Es obligatorio asignar una `Prioridad` (Nivel y Justificación).
- **Prioridad:** La justificación de la prioridad debe tener al menos **10 caracteres**.
- **Asignación de Responsable:** Para asignar un responsable, la solicitud debe estar previamente `CLASIFICADA`. Al asignar, el estado cambia automáticamente a `EN_ATENCION`.
- **Atención:** Solo se puede marcar como `ATENDIDA` si la solicitud está `EN_ATENCION` y ya tiene un responsable asignado. Se registra la fecha de atención.
- **Cierre:** Solo se puede cerrar (`CERRADA`) una solicitud que esté en estado `ATENDIDA`. Es obligatorio registrar una observación final y se captura la fecha de cierre.

### Acciones Excepcionales
- **Cancelación:** Una solicitud puede cancelarse (`CANCELADA`) en cualquier momento, **excepto** si ya ha sido finalizada (`ATENDIDA` o `CERRADA`). Requiere un motivo obligatorio.
- **Rechazo:** Solo se puede rechazar (`RECHAZADA`) una solicitud si se encuentra en estado `CLASIFICADA`. Requiere un motivo obligatorio.
- **Reapertura:** Una solicitud solo puede reabrirse si está `CERRADA`. Al reabrirse, el estado vuelve a `EN_ATENCION` y requiere un motivo.
- **Reasignación:** Se puede cambiar el responsable solo si la solicitud está en estado `EN_ATENCION`.

---

## 2. Reglas del Usuario

- **Identificación:** La cédula o ID del usuario es única y obligatoria.
- **Email:** Debe tener un formato válido (contener el símbolo '@'). Es el identificador para la autenticación.
- **Roles:** El sistema distingue entre `ADMINISTRADOR`, `PROFESOR` y `ESTUDIANTE`. Cada rol tiene permisos específicos en la API.
- **Estado:** Un usuario puede estar `ACTIVO` o `INACTIVO`. Solo los usuarios activos pueden ser solicitantes o responsables.

---

## 3. Reglas de Seguridad y Roles (Infraestructura)

- **Administrador:** Es el único autorizado para clasificar solicitudes, asignar responsables y cerrar casos.
- **Solicitante (Estudiante/Profesor):** Puede crear solicitudes y cancelarlas antes de que sean atendidas.
- **Responsable (Profesor/Administrador):** Es el encargado de gestionar la solicitud una vez asignada.
- **Autenticación:** Toda petición a la API de solicitudes (excepto creación de usuario) requiere un token JWT válido generado mediante el login.
