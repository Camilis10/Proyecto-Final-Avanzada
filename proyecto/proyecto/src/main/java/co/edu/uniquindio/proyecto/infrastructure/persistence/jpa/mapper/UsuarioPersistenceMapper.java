package co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.mapper;

import co.edu.uniquindio.proyecto.domain.entity.*;
import co.edu.uniquindio.proyecto.domain.valueobject.Email;
import co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.entity.UsuarioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioPersistenceMapper {

    @Mapping(target = "id", source = "identificacion")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "password", source = "password")
    @Mapping(target = "rol", source = "rol")
   // @Mapping(target = "activo", source = "activo")
    @Mapping(target = "solicitudesRealizadas", ignore = true)
    @Mapping(target = "solicitudesAsignadas", ignore = true)
    UsuarioEntity toEntity(Usuario domain);

    default Usuario toDomain(UsuarioEntity entity) {
        if (entity == null) return null;
        
        Email email = new Email(entity.getEmail());
        Usuario usuario = switch (entity.getRol()) {
            case ESTUDIANTE -> new Estudiante(entity.getId(), entity.getNombreCompleto(), email, entity.getPassword());
            case PROFESOR -> new Profesor(entity.getId(), entity.getNombreCompleto(), email, entity.getPassword());
            case ADMINISTRADOR -> new Administrador(entity.getId(), entity.getNombreCompleto(), email, entity.getPassword());
        };

        if (!entity.isActivo()) {
            usuario.desactivar();
        }
        return usuario;
    }

    /**
     * Método de mapeo automático para convertir el objeto de valor Email a String.
     */
    default String map(Email email) {
        return email != null ? email.getDireccion() : null;
    }

    /**
     * Método de mapeo automático para convertir String a objeto de valor Email.
     */
    default Email map(String email) {
        return email != null ? new Email(email) : null;
    }
}
