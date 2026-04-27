package co.edu.uniquindio.proyecto.infrastructure.rest.dto.response;

import java.time.LocalDateTime;

/**
 * DTO para representar un evento en el historial de la solicitud.
 */
public record EventoHistorialResponse(
        LocalDateTime fecha,
        String descripcion,
        String estadoRelacionado,
        String usuarioNombre
) {}
