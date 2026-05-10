package co.edu.uniquindio.proyecto.application.usecase;

import co.edu.uniquindio.proyecto.domain.entity.Solicitud;
import co.edu.uniquindio.proyecto.domain.entity.Usuario;
import co.edu.uniquindio.proyecto.domain.repository.SolicitudRepository;
import co.edu.uniquindio.proyecto.domain.repository.UsuarioRepository;
import co.edu.uniquindio.proyecto.domain.service.GestionSolicitudService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
@DisplayName("Casos de Uso - Gestión de Cierre de Solicitudes")
class CerrarSolicitudUseCaseTest {

    @Mock
    private SolicitudRepository solicitudRepository;
    
    @Mock
    private UsuarioRepository usuarioRepository;
    
    @Mock
    private GestionSolicitudService gestionService;

    @InjectMocks
    private CerrarSolicitudUseCase cerrarSolicitudUseCase;

    @Test
    @DisplayName("Debería cerrar la solicitud exitosamente cuando los datos son válidos")
    void deberiaCerrarSolicitudExitosamente() {
        // given
        String idSolicitud = "SOL-123";
        String idAdmin = "ADMIN-1";
        String observacion = "Cierre exitoso.";
        
        Solicitud solicitudMock = mock(Solicitud.class);
        Usuario adminMock = mock(Usuario.class);

        given(solicitudRepository.findById(idSolicitud)).willReturn(Optional.of(solicitudMock));
        given(usuarioRepository.findById(idAdmin)).willReturn(Optional.of(adminMock));

        // when
        cerrarSolicitudUseCase.ejecutar(idSolicitud, observacion, idAdmin);

        // then
        then(gestionService).should(times(1)).cerrarSolicitud(solicitudMock, observacion, adminMock);
        then(solicitudRepository).should(times(1)).save(solicitudMock);
    }

    @Test
    @DisplayName("Debería lanzar excepción si la solicitud no existe")
    void deberiaLanzarExcepcionSiSolicitudNoExiste() {
        given(solicitudRepository.findById(anyString())).willReturn(Optional.empty());

        assertThatThrownBy(() -> cerrarSolicitudUseCase.ejecutar("INV-1", "obs", "user"))
                .isInstanceOf(RuntimeException.class);
    }
}
