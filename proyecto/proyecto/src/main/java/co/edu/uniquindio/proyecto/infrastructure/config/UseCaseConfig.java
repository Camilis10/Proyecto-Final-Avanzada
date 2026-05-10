package co.edu.uniquindio.proyecto.infrastructure.config;

import co.edu.uniquindio.proyecto.application.usecase.*;
import co.edu.uniquindio.proyecto.domain.repository.SolicitudRepository;
import co.edu.uniquindio.proyecto.domain.repository.UsuarioRepository;
import co.edu.uniquindio.proyecto.domain.service.AsignacionResponsableService;
import co.edu.uniquindio.proyecto.domain.service.ClasificadorSolicitudService;
import co.edu.uniquindio.proyecto.domain.service.GeneradorCodigoService;
import co.edu.uniquindio.proyecto.domain.service.GestionSolicitudService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public CrearSolicitudUseCase crearSolicitudUseCase(SolicitudRepository solicitudRepository, UsuarioRepository usuarioRepository, GeneradorCodigoService generadorCodigo) {
        return new CrearSolicitudUseCase(solicitudRepository, usuarioRepository, generadorCodigo);
    }

    @Bean
    public ObtenerSolicitudUseCase obtenerSolicitudUseCase(SolicitudRepository solicitudRepository) {
        return new ObtenerSolicitudUseCase(solicitudRepository);
    }

    @Bean
    public ListarSolicitudesUseCase listarSolicitudesUseCase(SolicitudRepository solicitudRepository) {
        return new ListarSolicitudesUseCase(solicitudRepository);
    }

    @Bean
    public ObtenerHistorialSolicitudUseCase obtenerHistorialSolicitudUseCase(SolicitudRepository solicitudRepository) {
        return new ObtenerHistorialSolicitudUseCase(solicitudRepository);
    }

    @Bean
    public ClasificarSolicitudUseCase clasificarSolicitudUseCase(SolicitudRepository solicitudRepository, UsuarioRepository usuarioRepository, ClasificadorSolicitudService service) {
        return new ClasificarSolicitudUseCase(solicitudRepository, usuarioRepository, service);
    }

    @Bean
    public AsignarResponsableUseCase asignarResponsableUseCase(SolicitudRepository solicitudRepository, UsuarioRepository usuarioRepository, AsignacionResponsableService service) {
        return new AsignarResponsableUseCase(solicitudRepository, usuarioRepository, service);
    }

    @Bean
    public ReasignarResponsableUseCase reasignarResponsableUseCase(SolicitudRepository solicitudRepository, UsuarioRepository usuarioRepository, AsignacionResponsableService service) {
        return new ReasignarResponsableUseCase(solicitudRepository, usuarioRepository, service);
    }

    @Bean
    public AtenderSolicitudUseCase atenderSolicitudUseCase(SolicitudRepository solicitudRepository, UsuarioRepository usuarioRepository) {
        return new AtenderSolicitudUseCase(solicitudRepository, usuarioRepository);
    }

    @Bean
    public CerrarSolicitudUseCase cerrarSolicitudUseCase(SolicitudRepository solicitudRepository, UsuarioRepository usuarioRepository, GestionSolicitudService service) {
        return new CerrarSolicitudUseCase(solicitudRepository, usuarioRepository, service);
    }

    @Bean
    public CancelarSolicitudUseCase cancelarSolicitudUseCase(SolicitudRepository solicitudRepository, UsuarioRepository usuarioRepository, GestionSolicitudService service) {
        return new CancelarSolicitudUseCase(solicitudRepository, usuarioRepository, service);
    }

    @Bean
    public RechazarSolicitudUseCase rechazarSolicitudUseCase(SolicitudRepository solicitudRepository, UsuarioRepository usuarioRepository, GestionSolicitudService service) {
        return new RechazarSolicitudUseCase(solicitudRepository, usuarioRepository, service);
    }

    @Bean
    public ReabrirSolicitudUseCase reabrirSolicitudUseCase(SolicitudRepository solicitudRepository, UsuarioRepository usuarioRepository, GestionSolicitudService service) {
        return new ReabrirSolicitudUseCase(solicitudRepository, usuarioRepository, service);
    }

    @Bean
    public CrearUsuarioUseCase crearUsuarioUseCase(UsuarioRepository usuarioRepository, org.springframework.security.crypto.password.PasswordEncoder passwordEncoder) {
        return new CrearUsuarioUseCase(usuarioRepository, passwordEncoder);
    }
}
