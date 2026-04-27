package co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.repository;

import co.edu.uniquindio.proyecto.domain.valueobject.EstadoSolicitud;
import co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.entity.SolicitudEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudJpaRepository extends JpaRepository<SolicitudEntity, String>, JpaSpecificationExecutor<SolicitudEntity> {
    Page<SolicitudEntity> findByEstado(EstadoSolicitud estado, Pageable pageable);
    java.util.List<SolicitudEntity> findBySolicitanteId(String idSolicitante);
}
