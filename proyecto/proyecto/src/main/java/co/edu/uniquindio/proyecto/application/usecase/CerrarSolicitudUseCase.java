package co.edu.uniquindio.proyecto.application.usecase;

import co.edu.uniquindio.proyecto.domain.entity.Solicitud;
import co.edu.uniquindio.proyecto.domain.entity.Usuario;
import co.edu.uniquindio.proyecto.domain.exception.RecursoNoEncontradoException;
import co.edu.uniquindio.proyecto.domain.repository.SolicitudRepository;
import co.edu.uniquindio.proyecto.domain.repository.UsuarioRepository;
import co.edu.uniquindio.proyecto.domain.service.GestionSolicitudService;
import lombok.RequiredArgsConstructor;

/**
 * Cierra una solicitud atendida.
 */
@RequiredArgsConstructor
public class CerrarSolicitudUseCase {

    private final SolicitudRepository repository;
    private final UsuarioRepository usuarioRepository;
    private final GestionSolicitudService service;

    public Solicitud ejecutar(String idSolicitud, String observacion, String idActor) {

        Solicitud solicitud = repository.findById(idSolicitud)
                .orElseThrow(() -> new RecursoNoEncontradoException("Solicitud no encontrada con ID: " + idSolicitud));

        Usuario actor = usuarioRepository.findById(idActor)
                .orElseThrow(() -> new RecursoNoEncontradoException("Actor no encontrado con ID: " + idActor));

        service.cerrarSolicitud(solicitud, observacion, actor);

        return repository.save(solicitud);
    }
}
