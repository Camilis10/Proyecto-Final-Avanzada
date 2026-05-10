package co.edu.uniquindio.proyecto.infrastructure.rest.dto.request;

import co.edu.uniquindio.proyecto.domain.valueobject.EstadoSolicitud;

public record SolicitudFilterRequest(
    Integer page,
    Integer size,
    EstadoSolicitud estado,
    String tipo,
    String idSolicitante,
    String idResponsable
) {
    public SolicitudFilterRequest {
        if (page == null) page = 0;
        if (size == null) size = 10;
    }
}
