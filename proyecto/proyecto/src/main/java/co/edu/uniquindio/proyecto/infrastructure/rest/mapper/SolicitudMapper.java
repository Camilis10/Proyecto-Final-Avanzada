package co.edu.uniquindio.proyecto.infrastructure.rest.mapper;

import co.edu.uniquindio.proyecto.infrastructure.rest.dto.response.*;
import co.edu.uniquindio.proyecto.domain.entity.Solicitud;
import co.edu.uniquindio.proyecto.domain.valueobject.EventoHistorial;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SolicitudMapper {

    @Mapping(target = "id", expression = "java(solicitud.getId().getValor())")
    @Mapping(target = "tipoNombre", expression = "java(solicitud.getTipo().name())")
    @Mapping(target = "solicitanteNombre", source = "solicitante.nombreCompleto")
    @Mapping(target = "responsableNombre", expression = "java(solicitud.getResponsable() != null ? solicitud.getResponsable().getNombreCompleto() : \"No asignado\")")
    @Mapping(target = "prioridadNivel", expression = "java(solicitud.getPrioridad() != null ? solicitud.getPrioridad().nivel() : \"Sin clasificar\")")
    @Mapping(target = "canal", expression = "java(solicitud.getCanal().name())")
    @Mapping(target = "estado", expression = "java(solicitud.getEstado().name())")
    SolicitudDetalleResponse toDetalleResponse(Solicitud solicitud);

    @Mapping(target = "id", expression = "java(solicitud.getId().getValor())")
    @Mapping(target = "tipoNombre", expression = "java(solicitud.getTipo().name())")
    @Mapping(target = "descripcionBreve", expression = "java(solicitud.getDescripcion() != null && solicitud.getDescripcion().length() > 50 ? solicitud.getDescripcion().substring(0, 47) + \"...\" : solicitud.getDescripcion())")
    @Mapping(target = "solicitanteNombre", source = "solicitante.nombreCompleto")
    @Mapping(target = "prioridadNivel", expression = "java(solicitud.getPrioridad() != null ? solicitud.getPrioridad().nivel() : \"S/C\")")
    @Mapping(target = "estado", expression = "java(solicitud.getEstado().name())")
    SolicitudResumenResponse toResumenResponse(Solicitud solicitud);

    List<SolicitudResumenResponse> toResumenResponseList(List<Solicitud> solicitudes);

    @Mapping(target = "usuarioNombre", source = "actor.nombreCompleto")
    @Mapping(target = "estadoRelacionado", expression = "java(evento.estadoRelacionado().name())")
    EventoHistorialResponse toHistorialResponse(EventoHistorial evento);

    List<EventoHistorialResponse> toHistorialResponseList(List<EventoHistorial> eventos);
}
