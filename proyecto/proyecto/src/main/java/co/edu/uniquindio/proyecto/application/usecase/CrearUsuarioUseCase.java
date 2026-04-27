package co.edu.uniquindio.proyecto.application.usecase;

import co.edu.uniquindio.proyecto.domain.entity.Administrador;
import co.edu.uniquindio.proyecto.domain.entity.Estudiante;
import co.edu.uniquindio.proyecto.domain.entity.Profesor;
import co.edu.uniquindio.proyecto.domain.entity.Usuario;
import co.edu.uniquindio.proyecto.domain.repository.UsuarioRepository;
import co.edu.uniquindio.proyecto.domain.valueobject.Email;

/**
 * Caso de uso para registrar nuevos usuarios en el sistema.
 */
public class CrearUsuarioUseCase {

    private final UsuarioRepository repository;

    public CrearUsuarioUseCase(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario ejecutar(String identificacion, String nombreCompleto, String emailStr, String password, String tipoUsuario) {

        if (repository.existsById(identificacion)) {
            throw new IllegalArgumentException("Ya existe un usuario con esa identificación");
        }

        Email email = new Email(emailStr);

        Usuario nuevoUsuario = switch (tipoUsuario.toUpperCase()) {
            case "ESTUDIANTE" -> new Estudiante(identificacion, nombreCompleto, email, password);
            case "PROFESOR" -> new Profesor(identificacion, nombreCompleto, email, password);
            case "ADMINISTRADOR" -> new Administrador(identificacion, nombreCompleto, email, password);
            default -> throw new IllegalArgumentException("Tipo de usuario no válido: " + tipoUsuario);
        };

        return repository.save(nuevoUsuario);
    }
}
