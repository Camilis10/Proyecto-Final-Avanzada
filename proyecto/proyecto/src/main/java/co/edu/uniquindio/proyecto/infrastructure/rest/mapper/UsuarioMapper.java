package co.edu.uniquindio.proyecto.infrastructure.rest.mapper;

import co.edu.uniquindio.proyecto.infrastructure.rest.dto.response.UsuarioDetalleResponse;
import co.edu.uniquindio.proyecto.domain.entity.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "identificacion", source = "identificacion")
    @Mapping(target = "email", source = "email.direccion")
    @Mapping(target = "tipo", expression = "java(usuario.getClass().getSimpleName().toUpperCase())")
    @Mapping(target = "activo", expression = "java(usuario.estaActivo())")
    UsuarioDetalleResponse toDetalleResponse(Usuario usuario);

    List<UsuarioDetalleResponse> toDetalleResponseList(List<Usuario> usuarios);
}
