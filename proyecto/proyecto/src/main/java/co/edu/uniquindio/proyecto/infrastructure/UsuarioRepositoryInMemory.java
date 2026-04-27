package co.edu.uniquindio.proyecto.infrastructure;

import co.edu.uniquindio.proyecto.domain.entity.Usuario;
import co.edu.uniquindio.proyecto.domain.repository.UsuarioRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioRepositoryInMemory implements UsuarioRepository {

    private final List<Usuario> usuarios = new ArrayList<>();

    @Override
    public Optional<Usuario> findById(String id) {
        return usuarios.stream()
                .filter(u -> u.getIdentificacion().equals(id))
                .findFirst();
    }

    @Override
    public List<Usuario> findAll() {
        return new ArrayList<>(usuarios);
    }

    @Override
    public Usuario save(Usuario usuario) {
        usuarios.removeIf(u -> u.getIdentificacion().equals(usuario.getIdentificacion()));
        usuarios.add(usuario);
        return usuario;
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        return usuarios.stream()
                .filter(u -> u.getEmail().getDireccion().equalsIgnoreCase(email))
                .findFirst();
    }

    @Override
    public boolean existsById(String id) {
        return usuarios.stream().anyMatch(u -> u.getIdentificacion().equals(id));
    }
}
