package co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.entity;

import co.edu.uniquindio.proyecto.domain.valueobject.EstadoSolicitud;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.time.LocalDateTime;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventoHistorialVO {

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoSolicitud estado;

    @Column(nullable = false)
    private String actorId; // Guardamos el ID del actor para simplicidad en el historial
}
