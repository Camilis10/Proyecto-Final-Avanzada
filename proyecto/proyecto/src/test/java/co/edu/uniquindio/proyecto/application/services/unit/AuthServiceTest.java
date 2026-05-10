package co.edu.uniquindio.proyecto.application.services.unit;

import co.edu.uniquindio.proyecto.domain.entity.Usuario;
import co.edu.uniquindio.proyecto.domain.entity.Administrador;
import co.edu.uniquindio.proyecto.domain.repository.UsuarioRepository;
import co.edu.uniquindio.proyecto.domain.valueobject.Email;
import co.edu.uniquindio.proyecto.infrastructure.security.AuthService;
import co.edu.uniquindio.proyecto.infrastructure.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UsuarioRepository repositoryMock;

    @Mock
    private JwtService jwtServiceMock;

    @Mock
    private AuthenticationManager authManagerMock;

    @InjectMocks
    private AuthService authService;

    private Usuario baseUsuario;

    @BeforeEach
    void setUp() {
        baseUsuario = new Administrador(
                "123",
                "Admin Test",
                new Email("admin@test.com"),
                "adminpass"
        );
    }

    @Test
    void testLoginRetornaToken() {
        // [ARRANGE]
        when(authManagerMock.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(null);

        when(repositoryMock.findByEmail(anyString()))
                .thenReturn(Optional.of(baseUsuario));

        when(jwtServiceMock.generateToken(any(UserDetails.class)))
                .thenReturn("eyJzb21lVG9rZW4i...");

        // [ACT]
        var response = authService.login("admin@test.com", "adminpass");

        // [ASSERT]
        assertNotNull(response);
        assertEquals("eyJzb21lVG9rZW4i...", response);

        verify(authManagerMock, times(1)).authenticate(any(UsernamePasswordAuthenticationToken.class));
        verify(jwtServiceMock, times(1)).generateToken(any(UserDetails.class));
    }
}
