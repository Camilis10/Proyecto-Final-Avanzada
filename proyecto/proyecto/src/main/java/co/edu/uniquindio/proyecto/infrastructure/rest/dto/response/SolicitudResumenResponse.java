package co.edu.uniquindio.proyecto.infrastructure.rest.dto.response;

/**
 * DTO resumido para listados de solicitudes.
 */
public record SolicitudResumenResponse(
        String id,
        String tipoNombre,
        String descripcionBreve,
        String estado,
        String solicitanteNombre,
        String prioridadNivel
) {}
