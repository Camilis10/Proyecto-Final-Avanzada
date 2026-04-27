package co.edu.uniquindio.proyecto.infrastructure.rest.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para operaciones que requieren una observación.
 *
 * <p>Se utiliza en acciones como cierre de solicitudes.</p>
 */
public record ObservacionRequest(

        @NotBlank(message = "La observación es obligatoria")
        @Size(min = 10, max = 500,
                message = "La observación debe tener entre 10 y 500 caracteres")
        String observacion,

        @NotBlank(message = "El ID del actor es obligatorio")
        String actorId

) {}
