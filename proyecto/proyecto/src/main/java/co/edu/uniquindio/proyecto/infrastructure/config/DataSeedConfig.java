package co.edu.uniquindio.proyecto.infrastructure.config;

import co.edu.uniquindio.proyecto.domain.valueobject.Rol;
import co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.entity.UsuarioEntity;
import co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.repository.UsuarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataSeedConfig {

    private final UsuarioJpaRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner loadData() {
        return args -> {
            if (repository.count() == 0) {
                repository.save(UsuarioEntity.builder()
                        .id("admin-01")
                        .nombreCompleto("Administrador del Sistema")
                        .email("admin@triage.com")
                        .password(passwordEncoder.encode("admin123"))
                        .rol(Rol.ADMINISTRADOR)
                        .build());

                repository.save(UsuarioEntity.builder()
                        .id("prof-01")
                        .nombreCompleto("Profesor Demo")
                        .email("profesor@triage.com")
                        .password(passwordEncoder.encode("profesor123"))
                        .rol(Rol.PROFESOR)
                        .build());

                repository.save(UsuarioEntity.builder()
                        .id("est-01")
                        .nombreCompleto("Estudiante Demo")
                        .email("estudiante@triage.com")
                        .password(passwordEncoder.encode("estudiante123"))
                        .rol(Rol.ESTUDIANTE)
                        .build());
            }
        };
    }
}
