package co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.mapper;

import co.edu.uniquindio.proyecto.domain.valueobject.EventoHistorial;
import co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.entity.EventoHistorialVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EventoHistorialPersistenceMapper {

    @Mapping(target = "estado", source = "estadoRelacionado")
    @Mapping(target = "actorId", source = "actor.identificacion")
    EventoHistorialVO toVO(EventoHistorial domain);

    @Mapping(target = "estadoRelacionado", source = "estado")
    @Mapping(target = "actor", ignore = true)
    EventoHistorial toDomain(EventoHistorialVO vo);
}
