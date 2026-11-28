package mx.edu.utez.veterinaria.controller;

import jakarta.validation.Valid;
import mx.edu.utez.veterinaria.dto.*;
import mx.edu.utez.veterinaria.model.EstadoCita;
import mx.edu.utez.veterinaria.service.CitaService;
import mx.edu.utez.veterinaria.service.ConsultaService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/citas")
public class CitaController {

    private final CitaService servicio;
    private final ConsultaService consultaService;

    public CitaController(CitaService servicio, ConsultaService consultaService) {
        this.servicio = servicio;
        this.consultaService = consultaService;
    }

    @GetMapping
    public ResponseEntity<List<CitaResponse>> listar(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) Long veterinarioId,
            @RequestParam(required = false) Long mascotaId,
            @RequestParam(required = false) EstadoCita estado) {
        return ResponseEntity.ok(servicio.listar(fecha, veterinarioId, mascotaId, estado));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitaDetalleResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(servicio.obtener(id));
    }

    @PostMapping
    public ResponseEntity<CitaResponse> agendar(@Valid @RequestBody CitaRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.agendar(datos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CitaResponse> reprogramar(@PathVariable Long id, @Valid @RequestBody CitaRequest datos) {
        return ResponseEntity.ok(servicio.reprogramar(id, datos));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<CitaDetalleResponse> cambiarEstado(@PathVariable Long id, @Valid @RequestBody EstadoCitaRequest datos) {
        return ResponseEntity.ok(servicio.cambiarEstado(id, datos.getEstado()));
    }

    @PostMapping("/{id}/notas")
    public ResponseEntity<NotaClinicaResponse> registrarNota(@PathVariable Long id,
                                                             @Valid @RequestBody NotaClinicaRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consultaService.registrarNota(id, datos));
    }

    @PostMapping("/{id}/atenciones")
    public ResponseEntity<AtencionAplicadaResponse> aplicarAtencion(@PathVariable Long id,
                                                                    @Valid @RequestBody AtencionAplicadaRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consultaService.aplicarAtencion(id, datos));
    }

    @PostMapping("/{id}/insumos")
    public ResponseEntity<UsoInsumoResponse> registrarUsoInsumo(@PathVariable Long id,
                                                                @Valid @RequestBody UsoInsumoRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consultaService.registrarUsoInsumo(id, datos));
    }
}
