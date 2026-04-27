package co.edu.uniquindio.proyecto.infrastructure.rest.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para clasificar una solicitud.
 *
 * <p>Permite asignar una prioridad y justificar la clasificación.</p>
 */
public record ClasificarSolicitudRequest(

        @NotBlank(message = "El ID de la solicitud es obligatorio")
        String idSolicitud,

        @NotBlank(message = "La prioridad es obligatoria")
        String prioridad,

        @NotBlank(message = "La justificación es obligatoria")
        @Size(min = 10, message = "Debe tener al menos 10 caracteres")
        String justificacion,

        @NotBlank(message = "El ID del actor es obligatorio")
        String actorId

) {}
