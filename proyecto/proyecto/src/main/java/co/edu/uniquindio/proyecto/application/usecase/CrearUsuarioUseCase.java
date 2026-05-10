package co.edu.uniquindio.proyecto.application.usecase;

import co.edu.uniquindio.proyecto.domain.entity.Administrador;
import co.edu.uniquindio.proyecto.domain.entity.Estudiante;
import co.edu.uniquindio.proyecto.domain.entity.Profesor;
import co.edu.uniquindio.proyecto.domain.entity.Usuario;
import co.edu.uniquindio.proyecto.domain.repository.UsuarioRepository;
import co.edu.uniquindio.proyecto.domain.valueobject.Email;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Caso de uso para registrar nuevos usuarios en el sistema.
 */
public class CrearUsuarioUseCase {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public CrearUsuarioUseCase(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario ejecutar(String identificacion, String nombreCompleto, String emailStr, String password, String tipoUsuario) {

        if (repository.existsById(identificacion)) {
            throw new IllegalArgumentException("Ya existe un usuario con esa identificación");
        }

        Email email = new Email(emailStr);
        String passwordEncriptada = passwordEncoder.encode(password);

        Usuario nuevoUsuario = switch (tipoUsuario.toUpperCase()) {
            case "ESTUDIANTE" -> new Estudiante(identificacion, nombreCompleto, email, passwordEncriptada);
            case "PROFESOR" -> new Profesor(identificacion, nombreCompleto, email, passwordEncriptada);
            case "ADMINISTRADOR" -> new Administrador(identificacion, nombreCompleto, email, passwordEncriptada);
            default -> throw new IllegalArgumentException("Tipo de usuario no válido: " + tipoUsuario);
        };

        return repository.save(nuevoUsuario);
    }
}
