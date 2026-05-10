package co.edu.uniquindio.proyecto.domain;

import co.edu.uniquindio.proyecto.domain.entity.Estudiante;
import co.edu.uniquindio.proyecto.domain.entity.Solicitud;
import co.edu.uniquindio.proyecto.domain.valueobject.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Dominio - Entidad Solicitud")
class SolicitudTest {

    @Test
    @DisplayName("Nueva Solicitud -> Debería inicializarse correctamente con Value Objects")
    void deberiaInicializarCorrectamente() {
        // given
        Estudiante solicitante = new Estudiante("1", "Pepe", new Email("pepe@email.com"), "123");
        
        // Usamos los tipos exactos que pide el constructor de Solicitud
        CodigoSolicitud codigo = new CodigoSolicitud("SOL-001");
        TipoSolicitud tipo = TipoSolicitud.CONSULTA; 
        CanalOrigen canal = CanalOrigen.WEB;

        // when
        Solicitud solicitud = new Solicitud(codigo, tipo, "Descripción de prueba válida con longitud suficiente", canal, solicitante);

        // then
        assertThat(solicitud.getEstado()).isEqualTo(EstadoSolicitud.REGISTRADA);
        assertThat(solicitud.getId()).isEqualTo(codigo);
    }
}
