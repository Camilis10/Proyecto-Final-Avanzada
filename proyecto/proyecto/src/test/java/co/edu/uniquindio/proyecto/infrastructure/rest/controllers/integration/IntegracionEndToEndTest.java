package co.edu.uniquindio.proyecto.infrastructure.rest.controllers.integration;

import co.edu.uniquindio.proyecto.infrastructure.config.setup.test.LoginIntegrationTestUtil;
import co.edu.uniquindio.proyecto.infrastructure.config.setup.test.UsuarioTestDataLoader;
import co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.entity.UsuarioEntity;
import co.edu.uniquindio.proyecto.infrastructure.persistence.jpa.repository.UsuarioJpaRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class IntegracionEndToEndTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UsuarioJpaRepository usuarioRepository;

    private UsuarioEntity semillaGuardada;

    @BeforeEach
    void setupRealDatabase() {
        usuarioRepository.deleteAll();
        semillaGuardada = usuarioRepository.save(UsuarioTestDataLoader.usuarioAdminBase());
    }

    @Test
    void testTravesiaCompletaDePeticionAEndpointSeguro() throws Exception {
        // 1. Efectuamos el puente real del log-in
        String tokenVivo = LoginIntegrationTestUtil.obtenerTokenIntegro(
                semillaGuardada.getEmail(),
                "adminpass", // Contraseña plana que el Loader encripta
                mockMvc,
                objectMapper
        );

        // 2. Atacamos un endpoint protegido (Solicitudes)
        mockMvc.perform(get("/api/solicitudes/all")
                .header("Authorization", "Bearer " + tokenVivo))
                .andExpect(status().isOk());
    }
}
