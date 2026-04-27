package co.edu.uniquindio.proyecto.infrastructure.rest.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO para marcar una solicitud como atendida.
 *
 * <p>Representa la acción de finalizar el proceso de atención
 * por parte del responsable asignado.</p>
 */
public record AtenderSolicitudRequest(

        @NotBlank(message = "El ID de la solicitud es obligatorio")
        String idSolicitud,

        @NotBlank(message = "El ID del actor es obligatorio")
        String actorId

) {}
