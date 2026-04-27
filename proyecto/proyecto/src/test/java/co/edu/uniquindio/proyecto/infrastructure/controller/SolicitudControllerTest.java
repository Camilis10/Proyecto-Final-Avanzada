package co.edu.uniquindio.proyecto.infrastructure.controller;

import co.edu.uniquindio.proyecto.application.dto.request.*;
import co.edu.uniquindio.proyecto.application.dto.response.SolicitudDetalleResponse;
import co.edu.uniquindio.proyecto.application.usecase.*;
import co.edu.uniquindio.proyecto.infrastructure.rest.mapper.SolicitudMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SolicitudController.class)
class SolicitudControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean private CrearSolicitudUseCase crearSolicitudUseCase;
    @MockitoBean private ObtenerSolicitudUseCase obtenerSolicitudUseCase;
    @MockitoBean private ListarSolicitudesUseCase listarSolicitudesUseCase;
    @MockitoBean private ObtenerHistorialSolicitudUseCase obtenerHistorialSolicitudUseCase;
    @MockitoBean private ClasificarSolicitudUseCase clasificarSolicitudUseCase;
    @MockitoBean private AsignarResponsableUseCase asignarResponsableUseCase;
    @MockitoBean private ReasignarResponsableUseCase reasignarResponsableUseCase;
    @MockitoBean private AtenderSolicitudUseCase atenderSolicitudUseCase;
    @MockitoBean private CerrarSolicitudUseCase cerrarSolicitudUseCase;
    @MockitoBean private CancelarSolicitudUseCase cancelarSolicitudUseCase;
    @MockitoBean private RechazarSolicitudUseCase rechazarSolicitudUseCase;
    @MockitoBean private ReabrirSolicitudUseCase reabrirSolicitudUseCase;
    
    @MockitoBean private SolicitudMapper mapper;

    @Test
    void deberiaCrearSolicitud() throws Exception {
        CrearSolicitudRequest request = new CrearSolicitudRequest(
                "CUPO",
                "Descripción válida de más de veinte caracteres para pasar validación",
                "WEB",
                "1094"
        );

        SolicitudDetalleResponse mockResponse = new SolicitudDetalleResponse(
                "SOL-1", "CUPO", "Descripción...", "WEB", "REGISTRADA", 
                "Juan", "Admin", "ALTA", LocalDateTime.now(), Collections.emptyList()
        );

        when(crearSolicitudUseCase.ejecutar(anyString(), anyString(), anyString(), anyString())).thenReturn(null);
        when(mapper.toDetalleResponse(any())).thenReturn(mockResponse);

        mockMvc.perform(post("/api/solicitudes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());
    }

    @Test
    void deberiaListarSolicitudes() throws Exception {
        when(listarSolicitudesUseCase.ejecutar(any(), anyInt(), anyInt())).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/solicitudes"))
                .andExpect(status().isOk());
    }

    @Test
    void deberiaCerrarSolicitud() throws Exception {
        CerrarSolicitudRequest request = new CerrarSolicitudRequest(
                "SOL-123",
                "Observación válida de más de diez caracteres",
                "admin-1"
        );

        doNothing().when(cerrarSolicitudUseCase).ejecutar(anyString(), anyString(), anyString());

        mockMvc.perform(put("/api/solicitudes/SOL-123/cerrar")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    void noDeberiaCerrarSiObservacionEsCorta() throws Exception {
        CerrarSolicitudRequest request = new CerrarSolicitudRequest(
                "SOL-123",
                "Corta",
                "admin-1"
        );

        mockMvc.perform(put("/api/solicitudes/SOL-123/cerrar")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details.observacion").exists());
    }
}