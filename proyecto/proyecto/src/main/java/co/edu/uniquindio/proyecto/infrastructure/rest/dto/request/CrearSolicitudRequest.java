package co.edu.uniquindio.proyecto.infrastructure.rest.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para crear una nueva solicitud.
 */
public record CrearSolicitudRequest(

        @NotBlank(message = "El tipo es obligatorio")
        String tipo,

        @NotBlank(message = "La descripción es obligatoria")
        @Size(min = 20, max = 1000, message = "La descripción debe tener entre 20 y 1000 caracteres")
        String descripcion,

        @NotBlank(message = "El canal es obligatorio")
        String canal,

        @NotBlank(message = "El ID del solicitante es obligatorio")
        String idSolicitante

) {}
