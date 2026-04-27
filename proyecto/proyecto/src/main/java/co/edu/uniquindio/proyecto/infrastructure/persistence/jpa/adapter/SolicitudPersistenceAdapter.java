package co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.adapter;

import co.edu.uniquindio.proyecto.domain.entity.Solicitud;
import co.edu.uniquindio.proyecto.domain.repository.SolicitudRepository;
import co.edu.uniquindio.proyecto.domain.valueobject.EstadoSolicitud;
import co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.entity.SolicitudEntity;
import co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.mapper.SolicitudPersistenceMapper;
import co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.repository.SolicitudJpaRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.context.annotation.Primary;

@Component
@Primary
@RequiredArgsConstructor
public class SolicitudPersistenceAdapter implements SolicitudRepository {

    private final SolicitudJpaRepository jpaRepository;
    private final SolicitudPersistenceMapper mapper;

    @Override
    public Optional<Solicitud> findById(String id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Solicitud save(Solicitud solicitud) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(solicitud)));
    }

    @Override
    public List<Solicitud> findAll(int offset, int limit) {
        int page = limit > 0 ? offset / limit : 0;
        return jpaRepository.findAll(PageRequest.of(page, limit > 0 ? limit : 10))
                .getContent().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Solicitud> findByEstado(EstadoSolicitud estado, int offset, int limit) {
        int page = limit > 0 ? offset / limit : 0;
        return jpaRepository.findByEstado(estado, PageRequest.of(page, limit > 0 ? limit : 10))
                .getContent().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Solicitud> findByFiltros(EstadoSolicitud estado, String tipo, String idSolicitante, String idResponsable, int offset, int limit) {
        int page = limit > 0 ? offset / limit : 0;
        
        Specification<SolicitudEntity> spec = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            
            if (estado != null) {
                predicates.add(criteriaBuilder.equal(root.get("estado"), estado));
            }
            if (tipo != null && !tipo.isBlank()) {
                try {
                    co.edu.uniquindio.proyecto.domain.valueobject.TipoSolicitud tipoEnum = 
                        co.edu.uniquindio.proyecto.domain.valueobject.TipoSolicitud.of(tipo);
                    predicates.add(criteriaBuilder.equal(root.get("tipo"), tipoEnum));
                } catch (IllegalArgumentException e) {
                    // Si el tipo no es válido, no añadimos el predicado o manejamos como error
                }
            }
            if (idSolicitante != null && !idSolicitante.isBlank()) {
                predicates.add(criteriaBuilder.equal(root.get("solicitante").get("id"), idSolicitante));
            }
            if (idResponsable != null && !idResponsable.isBlank()) {
                predicates.add(criteriaBuilder.equal(root.get("responsable").get("id"), idResponsable));
            }
            
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        return jpaRepository.findAll(spec, PageRequest.of(page, limit > 0 ? limit : 10))
                .getContent().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Solicitud> findBySolicitanteIdentificacion(String idSolicitante) {
        return jpaRepository.findBySolicitanteId(idSolicitante).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}
