package co.edu.uniquindio.proyecto.infrastructure.rest.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para cerrar una solicitud.
 *
 * <p>Requiere una observación que justifique el cierre de la solicitud.</p>
 */
public record CerrarSolicitudRequest(

        @NotBlank(message = "El ID de la solicitud es obligatorio")
        String idSolicitud,

        @NotBlank(message = "La observación es obligatoria")
        @Size(min = 10, max = 500,
                message = "La observación debe tener entre 10 y 500 caracteres")
        String observacion,

        @NotBlank(message = "El ID del actor es obligatorio")
        String actorId

) {}
