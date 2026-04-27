package co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.entity;

import co.edu.uniquindio.proyecto.domain.valueobject.Rol;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioEntity {

    @Id
    private String id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String nombreCompleto;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Rol rol;

    @Column(nullable = false)
    private boolean activo;

    @OneToMany(mappedBy = "solicitante")
    private List<SolicitudEntity> solicitudesRealizadas;

    @OneToMany(mappedBy = "responsable")
    private List<SolicitudEntity> solicitudesAsignadas;
}
