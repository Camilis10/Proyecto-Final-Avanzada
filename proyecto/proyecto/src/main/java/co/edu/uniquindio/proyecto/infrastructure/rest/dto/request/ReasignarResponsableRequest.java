package co.edu.uniquindio.proyecto.infrastructure.rest.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO para reasignar el responsable de una solicitud.
 */
public record ReasignarResponsableRequest(

        @NotBlank(message = "El ID de la solicitud es obligatorio")
        String idSolicitud,

        @NotBlank(message = "El nuevo responsable es obligatorio")
        String nuevoResponsableId,

        @NotBlank(message = "El ID del actor es obligatorio")
        String actorId

) {}
