package co.edu.uniquindio.proyecto.infrastructure.rest.controller;

import co.edu.uniquindio.proyecto.infrastructure.rest.dto.request.CrearUsuarioRequest;
import co.edu.uniquindio.proyecto.infrastructure.rest.dto.response.UsuarioDetalleResponse;
import co.edu.uniquindio.proyecto.application.usecase.CrearUsuarioUseCase;
import co.edu.uniquindio.proyecto.domain.entity.Usuario;
import co.edu.uniquindio.proyecto.infrastructure.rest.mapper.UsuarioMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "Gestión de usuarios del sistema")
public class UsuarioController {

    private final CrearUsuarioUseCase crearUsuario;
    private final UsuarioMapper mapper;
    private final PasswordEncoder passwordEncoder;

    @PostMapping
    @Operation(summary = "Registrar un nuevo usuario (Estudiante/Profesor/Admin)")
    public ResponseEntity<UsuarioDetalleResponse> crear(@Valid @RequestBody CrearUsuarioRequest request) {
        Usuario usuario = crearUsuario.ejecutar(
                request.identificacion(),
                request.nombreCompleto(),
                request.email(),
                passwordEncoder.encode(request.password()),
                request.tipoUsuario()
        );
        return ResponseEntity.status(201).body(mapper.toDetalleResponse(usuario));
    }
}
