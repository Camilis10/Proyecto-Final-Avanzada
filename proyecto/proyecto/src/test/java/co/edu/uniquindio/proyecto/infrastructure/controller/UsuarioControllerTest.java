package co.edu.uniquindio.proyecto.infrastructure.controller;

import co.edu.uniquindio.proyecto.application.usecase.CrearUsuarioUseCase;
import co.edu.uniquindio.proyecto.domain.entity.Usuario;
import co.edu.uniquindio.proyecto.infrastructure.rest.controller.UsuarioController;
import co.edu.uniquindio.proyecto.infrastructure.rest.dto.request.CrearUsuarioRequest;
import co.edu.uniquindio.proyecto.infrastructure.rest.dto.response.UsuarioDetalleResponse;
import co.edu.uniquindio.proyecto.infrastructure.rest.mapper.UsuarioMapper;

import co.edu.uniquindio.proyecto.infrastructure.security.JwtService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.http.MediaType;

import org.springframework.security.test.context.support.WithMockUser;

import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;

import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UsuarioController.class)
@AutoConfigureMockMvc(addFilters = false)
@DisplayName("WebMvc Tests - Usuario Controller")
class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JwtService jwtService;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CrearUsuarioUseCase crearUsuarioUseCase;

    @MockitoBean
    private UsuarioMapper mapper;

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/usuarios -> Debería crear usuario exitosamente")
    void deberiaCrearUsuarioExitosamente() throws Exception {

        // given
        CrearUsuarioRequest request = new CrearUsuarioRequest(
                "1094",
                "Camilo",
                "camilo@uniquindio.edu.co",
                "password123",
                "ESTUDIANTE"
        );

        Usuario usuarioMock = mock(Usuario.class);

        UsuarioDetalleResponse response = new UsuarioDetalleResponse(
                "1094",
                "Camilo",
                "camilo@uniquindio.edu.co",
                "ESTUDIANTE",
                true
        );

        given(crearUsuarioUseCase.ejecutar(
                anyString(),
                anyString(),
                anyString(),
                anyString(),
                anyString()
        )).willReturn(usuarioMock);

        given(mapper.toDetalleResponse(any()))
                .willReturn(response);

        // when / then
        mockMvc.perform(post("/api/usuarios")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))

                .andExpect(jsonPath("$.identificacion").value("1094"))
                .andExpect(jsonPath("$.nombreCompleto").value("Camilo"))
                .andExpect(jsonPath("$.email").value("camilo@uniquindio.edu.co"))
                .andExpect(jsonPath("$.tipo").value("ESTUDIANTE"))
                .andExpect(jsonPath("$.activo").value(true));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/usuarios -> Debería retornar 400 cuando los datos son inválidos")
    void deberiaRetornar400CuandoDatosInvalidos() throws Exception {

        // given
        CrearUsuarioRequest request = new CrearUsuarioRequest(
                "",
                "",
                "",
                "",
                ""
        );

        // when / then
        mockMvc.perform(post("/api/usuarios")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isBadRequest());
    }
}