package co.edu.uniquindio.proyecto.domain.entity;

import co.edu.uniquindio.proyecto.domain.valueobject.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

class SolicitudTest {

    private Usuario estudiante;
    private Usuario admin;
    private Usuario profesor;

    @BeforeEach
    void setUp() {
        Email email = new Email("test@test.com");
        // Los constructores ahora requieren password y rol
        estudiante = new Estudiante("1", "Estudiante", email, "pass123");
        admin = new Administrador("2", "Admin", email, "pass123");
        profesor = new Profesor("3", "Profesor", email, "pass123");
    }

    @Test
    void debeCrearSolicitudEnEstadoRegistrada() {
        Solicitud solicitud = new Solicitud(
                new CodigoSolicitud("ABC-1234"),
                TipoSolicitud.CONSULTA,
                "Descripción de prueba con más de veinte caracteres",
                CanalOrigen.WEB,
                estudiante
        );

        assertEquals(EstadoSolicitud.REGISTRADA, solicitud.getEstado());
        assertEquals(1, solicitud.getHistorial().size());
    }

    @Test
    void debeCambiarAClasificada() {
        Solicitud solicitud = crearSolicitudBase();
        Prioridad prioridad = new Prioridad("ALTA", "Justificación válida de más de diez caracteres");
        
        solicitud.clasificar(prioridad, admin);

        assertEquals(EstadoSolicitud.CLASIFICADA, solicitud.getEstado());
        assertEquals(prioridad, solicitud.getPrioridad());
    }

    @Test
    void noDebeCerrarSiNoEstaAtendida() {
        Solicitud solicitud = crearSolicitudBase();
        
        assertThrows(IllegalStateException.class, () -> 
            solicitud.cerrar("Finalizado con observación", admin)
        );
    }

    @Test
    void debeSeguirFlujoCompleto() {
        Solicitud solicitud = crearSolicitudBase();
        
        // 1. Clasificar
        solicitud.clasificar(new Prioridad("MEDIA", "Justificación suficiente para el test"), admin);
        
        // 2. Asignar
        solicitud.asignarResponsable(profesor, admin);
        assertEquals(EstadoSolicitud.EN_ATENCION, solicitud.getEstado());
        
        // 3. Atender
        solicitud.marcarComoAtendida(profesor);
        assertEquals(EstadoSolicitud.ATENDIDA, solicitud.getEstado());
        
        // 4. Cerrar
        solicitud.cerrar("Atención verificada correctamente", admin);
        assertEquals(EstadoSolicitud.CERRADA, solicitud.getEstado());
    }

    private Solicitud crearSolicitudBase() {
        return new Solicitud(
                new CodigoSolicitud("ABC-1234"),
                TipoSolicitud.CONSULTA,
                "Descripción de prueba con más de veinte caracteres",
                CanalOrigen.WEB,
                estudiante
        );
    }
}
