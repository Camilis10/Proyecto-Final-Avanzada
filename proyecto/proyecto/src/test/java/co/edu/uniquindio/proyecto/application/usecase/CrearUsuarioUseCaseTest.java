package co.edu.uniquindio.proyecto.application.usecase;

import co.edu.uniquindio.proyecto.domain.entity.Usuario;
import co.edu.uniquindio.proyecto.domain.repository.UsuarioRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
class CrearUsuarioUseCaseTest {

    @Mock
    private UsuarioRepository repository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private CrearUsuarioUseCase crearUsuarioUseCase;

    @Test
    @DisplayName("Debería encriptar la contraseña y guardar el usuario cuando los datos son válidos")
    void deberiaGuardarUsuarioExitosamente() {
        // given (Dado que...)
        String passPlana = "secret123";
        String passEncriptada = "hashed-abc";
        
        given(repository.existsById(anyString())).willReturn(false);
        given(passwordEncoder.encode(passPlana)).willReturn(passEncriptada);
        given(repository.save(any(Usuario.class))).willAnswer(invocation -> invocation.getArgument(0));

        // when (Cuando se ejecuta...)
        Usuario resultado = crearUsuarioUseCase.ejecutar(
                "1094", "Camila Ramirez", "camila@email.com", passPlana, "ESTUDIANTE"
        );

        // then (Entonces verificamos...)
        assertThat(resultado).isNotNull();
        assertThat(resultado.getPassword()).isEqualTo(passEncriptada);
        assertThat(resultado.getNombreCompleto()).isEqualTo("Camila Ramirez");
        
        // Verificación de comportamiento
        then(passwordEncoder).should(times(1)).encode(passPlana);
        then(repository).should(times(1)).save(any());
    }

    @Test
    @DisplayName("Debería lanzar excepción si el ID ya está registrado")
    void deberiaLanzarExcepcionCuandoIdExiste() {
        // given
        given(repository.existsById("1094")).willReturn(true);

        // when / then
        assertThatThrownBy(() -> 
            crearUsuarioUseCase.ejecutar("1094", "Camila", "camila@email.com", "123", "ESTUDIANTE")
        )
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Ya existe un usuario");
    }
}
