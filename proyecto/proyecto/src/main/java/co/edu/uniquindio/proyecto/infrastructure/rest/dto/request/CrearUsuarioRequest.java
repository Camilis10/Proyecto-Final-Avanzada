package co.edu.uniquindio.proyecto.infrastructure.rest.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * DTO para crear un nuevo usuario en el sistema.
 */
public record CrearUsuarioRequest(

        @NotBlank(message = "La identificación es obligatoria")
        String identificacion,

        @NotBlank(message = "El nombre completo es obligatorio")
        String nombreCompleto,

        @NotBlank(message = "El email es obligatorio")
        @Email(message = "Debe ser un correo electrónico válido")
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
        String password,

        @NotBlank(message = "El tipo de usuario es obligatorio")
        @Pattern(regexp = "ESTUDIANTE|PROFESOR|ADMINISTRADOR", 
                 message = "El tipo de usuario debe ser ESTUDIANTE, PROFESOR o ADMINISTRADOR")
        String tipoUsuario

) {}
