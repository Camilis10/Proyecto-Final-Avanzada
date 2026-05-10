package co.edu.uniquindio.proyecto.infrastructure.config.setup.test;

import co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.entity.UsuarioEntity;
import co.edu.uniquindio.proyecto.domain.valueobject.Rol;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.UUID;

public class UsuarioTestDataLoader {
    public static final PasswordEncoder encoder = new BCryptPasswordEncoder();

    public static UsuarioEntity usuarioAdminBase() {
        return UsuarioEntity.builder()
                .id(UUID.randomUUID().toString())
                .email("admin@test.com")
                .password(encoder.encode("adminpass"))
                .nombreCompleto("Admin Test")
                .rol(Rol.ADMINISTRADOR)
                .activo(true)
                .build();
    }

    public static UsuarioEntity usuarioUserBase() {
        return UsuarioEntity.builder()
                .id(UUID.randomUUID().toString())
                .email("user@test.com")
                .password(encoder.encode("userpass"))
                .nombreCompleto("User Test")
                .rol(Rol.ESTUDIANTE)
                .activo(true)
                .build();
    }
}
