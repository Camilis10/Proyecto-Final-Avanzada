package co.edu.uniquindio.proyecto.infrastructure.rest.controllers.unit;

import co.edu.uniquindio.proyecto.application.usecase.*;
import co.edu.uniquindio.proyecto.infrastructure.rest.controller.SolicitudController;
import co.edu.uniquindio.proyecto.infrastructure.rest.mapper.SolicitudMapper;
import co.edu.uniquindio.proyecto.infrastructure.security.JwtService;
import co.edu.uniquindio.proyecto.infrastructure.security.SecurityConfig;
import co.edu.uniquindio.proyecto.infrastructure.config.ApplicationConfig;
import co.edu.uniquindio.proyecto.domain.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = SolicitudController.class)
@Import({SecurityConfig.class, ApplicationConfig.class, JwtService.class})
class SolicitudControllerUnitTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean private CrearSolicitudUseCase crear;
    @MockitoBean private ObtenerSolicitudUseCase obtener;
    @MockitoBean private ListarSolicitudesUseCase listar;
    @MockitoBean private ObtenerHistorialSolicitudUseCase historial;
    @MockitoBean private ClasificarSolicitudUseCase clasificar;
    @MockitoBean private AsignarResponsableUseCase asignar;
    @MockitoBean private ReasignarResponsableUseCase reasignar;
    @MockitoBean private AtenderSolicitudUseCase atender;
    @MockitoBean private CerrarSolicitudUseCase cerrar;
    @MockitoBean private CancelarSolicitudUseCase cancelar;
    @MockitoBean private RechazarSolicitudUseCase rechazar;
    @MockitoBean private ReabrirSolicitudUseCase reabrir;
    @MockitoBean private SolicitudMapper mapper;
    
    // Beans requeridos por ApplicationConfig que usa UsuarioJpaRepository
    @MockitoBean private co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.repository.UsuarioJpaRepository usuarioJpaRepository;

    @Test
    @WithMockUser(username = "test@user.com", roles = {"ADMINISTRADOR"})
    void testAccederAUnEndpointProtegidoYRetornar200() throws Exception {
        mockMvc.perform(get("/api/solicitudes/123"))
                .andExpect(status().isOk());
    }

    @Test
    void testAccederSinTokenRetorna403() throws Exception {
        mockMvc.perform(get("/api/solicitudes/123"))
                .andExpect(status().isForbidden());
    }
}
