package co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.mapper;

import co.edu.uniquindio.proyecto.domain.entity.Solicitud;
import co.edu.uniquindio.proyecto.domain.entity.Usuario;
import co.edu.uniquindio.proyecto.domain.valueobject.CodigoSolicitud;
import co.edu.uniquindio.proyecto.domain.valueobject.Prioridad;
import co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.entity.SolicitudEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {UsuarioPersistenceMapper.class, EventoHistorialPersistenceMapper.class})
public abstract class SolicitudPersistenceMapper {

    @Autowired
    protected UsuarioPersistenceMapper usuarioMapper;

    @Autowired
    protected EventoHistorialPersistenceMapper eventoMapper;

    @Mapping(target = "id", expression = "java(domain.getId().getValor())")
    @Mapping(target = "prioridad", expression = "java(domain.getPrioridad() != null ? co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.entity.enums.PrioridadNivel.valueOf(domain.getPrioridad().nivel()) : null)")
    @Mapping(target = "prioridadJustificacion", expression = "java(domain.getPrioridad() != null ? domain.getPrioridad().justificacion() : null)")
    public abstract SolicitudEntity toEntity(Solicitud domain);

    public Solicitud toDomain(SolicitudEntity entity) {
        if (entity == null) return null;

        Usuario solicitante = usuarioMapper.toDomain(entity.getSolicitante());
        Usuario responsable = entity.getResponsable() != null ? usuarioMapper.toDomain(entity.getResponsable()) : null;
        Prioridad prioridad = entity.getPrioridad() != null ? new Prioridad(entity.getPrioridad().name(), entity.getPrioridadJustificacion()) : null;

        java.util.List<co.edu.uniquindio.proyecto.domain.valueobject.EventoHistorial> historial = java.util.Collections.emptyList();
        if (entity.getHistorial() != null) {
            historial = entity.getHistorial().stream()
                    .map(vo -> {
                        // Reconstrucción manual para evitar fallos por records y actores nulos
                        Usuario actor = new co.edu.uniquindio.proyecto.domain.entity.Estudiante(
                                vo.getActorId(), 
                                "Usuario Sistema", 
                                new co.edu.uniquindio.proyecto.domain.valueobject.Email("sistema@uniquindio.edu.co"), 
                                "********"
                        );
                        return new co.edu.uniquindio.proyecto.domain.valueobject.EventoHistorial(
                                vo.getFecha(),
                                vo.getDescripcion(),
                                vo.getEstado(),
                                actor
                        );
                    })
                    .collect(Collectors.toList());
        }

        return new Solicitud(
                new CodigoSolicitud(entity.getId()),
                entity.getFechaCreacion(),
                entity.getFechaAtencion(),
                entity.getFechaCierre(),
                entity.getTipo(),
                entity.getDescripcion(),
                entity.getCanal(),
                solicitante,
                entity.getEstado(),
                responsable,
                prioridad,
                historial
        );
    }
}
