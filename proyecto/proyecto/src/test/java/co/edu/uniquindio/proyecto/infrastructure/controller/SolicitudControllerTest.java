package co.edu.uniquindio.proyecto.infrastructure.controller;

import co.edu.uniquindio.proyecto.application.usecase.*;
import co.edu.uniquindio.proyecto.domain.entity.Solicitud;
import co.edu.uniquindio.proyecto.infrastructure.rest.dto.request.CrearSolicitudRequest;
import co.edu.uniquindio.proyecto.infrastructure.rest.dto.response.SolicitudDetalleResponse;
import co.edu.uniquindio.proyecto.infrastructure.rest.mapper.SolicitudMapper;
import co.edu.uniquindio.proyecto.infrastructure.rest.controller.SolicitudController;

import co.edu.uniquindio.proyecto.infrastructure.security.JwtService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.http.MediaType;

import org.springframework.security.test.context.support.WithMockUser;

import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SolicitudController.class)
@DisplayName("WebMvc Tests - Solicitud Controller")
class SolicitudControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JwtService jwtService;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CrearSolicitudUseCase crearSolicitudUseCase;

    @MockitoBean
    private ObtenerSolicitudUseCase obtenerSolicitudUseCase;

    @MockitoBean
    private ListarSolicitudesUseCase listarSolicitudesUseCase;

    @MockitoBean
    private ObtenerHistorialSolicitudUseCase obtenerHistorialSolicitudUseCase;

    @MockitoBean
    private ClasificarSolicitudUseCase clasificarSolicitudUseCase;

    @MockitoBean
    private AsignarResponsableUseCase asignarResponsableUseCase;

    @MockitoBean
    private ReasignarResponsableUseCase reasignarResponsableUseCase;

    @MockitoBean
    private AtenderSolicitudUseCase atenderSolicitudUseCase;

    @MockitoBean
    private CerrarSolicitudUseCase cerrarSolicitudUseCase;

    @MockitoBean
    private CancelarSolicitudUseCase cancelarSolicitudUseCase;

    @MockitoBean
    private RechazarSolicitudUseCase rechazarSolicitudUseCase;

    @MockitoBean
    private ReabrirSolicitudUseCase reabrirSolicitudUseCase;

    @MockitoBean
    private SolicitudMapper mapper;

    @Test
    @WithMockUser
    @DisplayName("POST /api/solicitudes -> Debería crear solicitud y devolver 201")
    void deberiaCrearSolicitud() throws Exception {

        // given
        CrearSolicitudRequest request = new CrearSolicitudRequest(
                "CUPO",
                "Descripción larga de prueba...",
                "WEB",
                "1094"
        );

        Solicitud solicitudMock = mock(Solicitud.class);

        SolicitudDetalleResponse response = new SolicitudDetalleResponse(
                "SOL-1",
                "CUPO",
                "Descripción larga de prueba...",
                "WEB",
                "REGISTRADA",
                "User",
                "Admin",
                "ALTA",
                LocalDateTime.now(),
                Collections.emptyList()
        );

        given(crearSolicitudUseCase.ejecutar(
                anyString(),
                anyString(),
                anyString(),
                anyString()
        )).willReturn(solicitudMock);

        given(mapper.toDetalleResponse(solicitudMock))
                .willReturn(response);

        // when / then
        mockMvc.perform(post("/api/solicitudes")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))

                .andExpect(jsonPath("$.id").value("SOL-1"))
                .andExpect(jsonPath("$.tipoNombre").value("CUPO"))
                .andExpect(jsonPath("$.canal").value("WEB"))
                .andExpect(jsonPath("$.estado").value("REGISTRADA"))
                .andExpect(jsonPath("$.prioridadNivel").value("ALTA"));
    }

    @Test
    @WithMockUser
    @DisplayName("GET /api/solicitudes/all -> Debería devolver lista vacía")
    void deberiaListarSolicitudes() throws Exception {

        // given
        given(listarSolicitudesUseCase.ejecutar(
                any(),
                any(),
                any(),
                any(),
                anyInt(),
                anyInt()
        )).willReturn(Collections.emptyList());

        // when / then
        mockMvc.perform(get("/api/solicitudes/all")
                        .param("page", "0")
                        .param("size", "10"))

                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    @WithMockUser
    @DisplayName("POST /api/solicitudes -> Debería retornar 400 cuando los datos son inválidos")
    void deberiaRetornar400CuandoDatosInvalidos() throws Exception {

        // given
        CrearSolicitudRequest request = new CrearSolicitudRequest(
                "",
                "",
                "",
                ""
        );

        // when / then
        mockMvc.perform(post("/api/solicitudes")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("GET /api/solicitudes/all -> Debería retornar 401 sin autenticación")
    void deberiaRetornar401SinAutenticacion() throws Exception {

        mockMvc.perform(get("/api/solicitudes/all"))
                .andExpect(status().isUnauthorized());
    }
}