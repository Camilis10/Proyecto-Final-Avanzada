package co.edu.uniquindio.proyecto.infrastructure.rest.controller;

import co.edu.uniquindio.proyecto.infrastructure.rest.dto.request.*;
import co.edu.uniquindio.proyecto.infrastructure.rest.dto.response.*;
import co.edu.uniquindio.proyecto.application.usecase.*;
import co.edu.uniquindio.proyecto.domain.entity.Solicitud;
import co.edu.uniquindio.proyecto.domain.valueobject.EstadoSolicitud;
import co.edu.uniquindio.proyecto.domain.valueobject.Prioridad;
import co.edu.uniquindio.proyecto.infrastructure.rest.mapper.SolicitudMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
@RequiredArgsConstructor
@Tag(name = "Solicitudes", description = "Gestión del agregado Solicitud")
public class SolicitudController {

    private final CrearSolicitudUseCase crear;
    private final ObtenerSolicitudUseCase obtener;
    private final ListarSolicitudesUseCase listar;
    private final ObtenerHistorialSolicitudUseCase historial;
    private final ClasificarSolicitudUseCase clasificar;
    private final AsignarResponsableUseCase asignar;
    private final ReasignarResponsableUseCase reasignar;
    private final AtenderSolicitudUseCase atender;
    private final CerrarSolicitudUseCase cerrar;
    private final CancelarSolicitudUseCase cancelar;
    private final RechazarSolicitudUseCase rechazar;
    private final ReabrirSolicitudUseCase reabrir;
    private final SolicitudMapper mapper;

    private String obtenerUsuarioLogueado() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        return (auth != null) ? auth.getName() : "sistema";
    }

    @PostMapping
    @Operation(summary = "Crear una nueva solicitud")
    @ApiResponse(responseCode = "201", description = "Solicitud creada exitosamente")
    public ResponseEntity<SolicitudDetalleResponse> crear(@Valid @RequestBody CrearSolicitudRequest request) {
        Solicitud solicitud = crear.ejecutar(
                request.tipo(),
                request.descripcion(),
                request.canal(),
                request.idSolicitante()
        );
        SolicitudDetalleResponse response = mapper.toDetalleResponse(solicitud);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(response.id()).toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle de una solicitud")
    public ResponseEntity<SolicitudDetalleResponse> obtener(@PathVariable String id) {
        return ResponseEntity.ok(mapper.toDetalleResponse(obtener.ejecutar(id)));
    }

    @GetMapping("/all")
    @Operation(summary = "Listar todas las solicitudes con paginación y filtros")
    public ResponseEntity<List<SolicitudResumenResponse>> listar(@Valid SolicitudFilterRequest filter) {
        List<Solicitud> solicitudes = listar.ejecutar(
                filter.estado(),
                filter.tipo(),
                filter.idSolicitante(),
                filter.idResponsable(),
                filter.page(),
                filter.size()
        );
        return ResponseEntity.ok(mapper.toResumenResponseList(solicitudes));
    }

    @GetMapping("/{id}/historial")
    @Operation(summary = "Obtener historial de eventos de una solicitud")
    public ResponseEntity<List<EventoHistorialResponse>> historial(@PathVariable String id) {
        Solicitud solicitud = historial.ejecutar(id);
        return ResponseEntity.ok(mapper.toHistorialResponseList(solicitud.getHistorial()));
    }

    @PutMapping("/{id}/clasificar")
    @Operation(summary = "Clasificar una solicitud")
    public ResponseEntity<SolicitudDetalleResponse> clasificar(
            @PathVariable String id,
            @Valid @RequestBody ClasificarSolicitudRequest request) {
        Solicitud solicitud = clasificar.ejecutar(id, new Prioridad(request.prioridad(), request.justificacion()), obtenerUsuarioLogueado());
        return ResponseEntity.ok(mapper.toDetalleResponse(solicitud));
    }

    @PatchMapping("/{id}/responsable")
    @Operation(summary = "Asignar responsable a una solicitud")
    public ResponseEntity<SolicitudDetalleResponse> asignar(
            @PathVariable String id,
            @Valid @RequestBody AsignarResponsableRequest request) {
        Solicitud solicitud = asignar.ejecutar(id, request.idResponsable(), obtenerUsuarioLogueado());
        return ResponseEntity.ok(mapper.toDetalleResponse(solicitud));
    }

    @PostMapping("/{id}/atender")
    @Operation(summary = "Marcar solicitud como atendida")
    public ResponseEntity<SolicitudDetalleResponse> atender(@PathVariable String id) {
        Solicitud solicitud = atender.ejecutar(id, obtenerUsuarioLogueado());
        return ResponseEntity.ok(mapper.toDetalleResponse(solicitud));
    }

    @PutMapping("/{id}/cerrar")
    @Operation(summary = "Cerrar definitivamente una solicitud")
    public ResponseEntity<SolicitudDetalleResponse> cerrar(
            @PathVariable String id,
            @Valid @RequestBody CerrarSolicitudRequest request) {
        Solicitud solicitud = cerrar.ejecutar(id, request.observacion(), obtenerUsuarioLogueado());
        return ResponseEntity.ok(mapper.toDetalleResponse(solicitud));
    }

    @PostMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar una solicitud")
    public ResponseEntity<SolicitudDetalleResponse> cancelar(
            @PathVariable String id,
            @Valid @RequestBody CancelarSolicitudRequest request) {
        Solicitud solicitud = cancelar.ejecutar(id, request.motivo(), obtenerUsuarioLogueado());
        return ResponseEntity.ok(mapper.toDetalleResponse(solicitud));
    }

    @PostMapping("/{id}/rechazar")
    @Operation(summary = "Rechazar una solicitud")
    public ResponseEntity<SolicitudDetalleResponse> rechazar(
            @PathVariable String id,
            @Valid @RequestBody RechazarSolicitudRequest request) {
        Solicitud solicitud = rechazar.ejecutar(id, request.motivo(), obtenerUsuarioLogueado());
        return ResponseEntity.ok(mapper.toDetalleResponse(solicitud));
    }

    @PostMapping("/{id}/reabrir")
    @Operation(summary = "Reabrir una solicitud cerrada")
    public ResponseEntity<SolicitudDetalleResponse> reabrir(
            @PathVariable String id,
            @Valid @RequestBody ReabrirSolicitudRequest request) {
        Solicitud solicitud = reabrir.ejecutar(id, request.motivo(), obtenerUsuarioLogueado());
        return ResponseEntity.ok(mapper.toDetalleResponse(solicitud));
    }
}
