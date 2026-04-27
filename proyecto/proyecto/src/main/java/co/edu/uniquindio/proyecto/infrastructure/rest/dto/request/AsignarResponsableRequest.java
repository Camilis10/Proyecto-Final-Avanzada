package co.edu.uniquindio.proyecto.infrastructure.rest.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO para asignar o reasignar un responsable a una solicitud.
 *
 * <p>Contiene la información necesaria para definir el usuario responsable
 * de la atención de una solicitud.</p>
 */
public record AsignarResponsableRequest(

        @NotBlank(message = "El ID de la solicitud es obligatorio")
        String idSolicitud,

        @NotBlank(message = "El ID del responsable es obligatorio")
        String idResponsable,

        @NotBlank(message = "El ID del actor es obligatorio")
        String actorId

) {}
