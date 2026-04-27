package co.edu.uniquindio.proyecto.infrastructure.rest.dto.response;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO detallado para la respuesta de una solicitud.
 */
public record SolicitudDetalleResponse(
        String id,
        String tipoNombre,
        String descripcion,
        String canal,
        String estado,
        String solicitanteNombre,
        String responsableNombre,
        String prioridadNivel,
        LocalDateTime fechaCreacion,
        List<EventoHistorialResponse> historial
) {}
