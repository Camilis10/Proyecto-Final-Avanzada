package co.edu.uniquindio.proyecto.infrastructure.rest.dto.response;

/**
 * DTO para la respuesta de información de usuario.
 */
public record UsuarioDetalleResponse(
        String identificacion,
        String nombreCompleto,
        String email,
        String tipo,
        boolean activo
) {}
