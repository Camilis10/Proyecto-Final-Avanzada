# Reglas de Negocio del Sistema de Triage

## Flujo de Estados de una Solicitud
1.  **REGISTRADA**: Estado inicial al ser creada por un Estudiante.
2.  **CLASIFICADA**: El Administrador asigna una prioridad.
3.  **EN_ATENCION**: El Administrador asigna un Profesor responsable.
4.  **ATENDIDA**: El Profesor marca la solicitud como resuelta.
5.  **CERRADA**: El Administrador finaliza el ciclo tras validar la atención.

## Reglas de Transición
- Solo se puede **clasificar** una solicitud en estado `REGISTRADA`.
- Solo se puede **asignar responsable** si está `CLASIFICADA`.
- Solo se puede marcar como **atendida** si está `EN_ATENCION`.
- Solo se puede **cerrar** si está `ATENDIDA`.
- Las solicitudes pueden ser **canceladas** en cualquier estado previo a `ATENDIDA`.
- Una solicitud `CERRADA` puede ser **reabierta** por un Administrador si la solución no fue satisfactoria, regresando a `EN_ATENCION`.

## Roles y Permisos
- **ESTUDIANTE**: Puede crear solicitudes y cancelar las suyas.
- **PROFESOR**: Puede visualizar solicitudes asignadas y marcarlas como atendidas.
- **ADMINISTRADOR**: Tiene control total sobre la clasificación, asignación, cierre y reapertura de cualquier solicitud.
