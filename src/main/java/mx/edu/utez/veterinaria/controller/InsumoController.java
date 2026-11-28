package mx.edu.utez.veterinaria.controller;

import jakarta.validation.Valid;
import mx.edu.utez.veterinaria.dto.*;
import mx.edu.utez.veterinaria.service.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/insumos")
public class InsumoController {

    private final InsumoService servicio;

    public InsumoController(InsumoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<List<InsumoResponse>> listar() {
        return ResponseEntity.ok(servicio.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InsumoResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(servicio.obtener(id));
    }

    @PostMapping
    public ResponseEntity<InsumoResponse> crear(@Valid @RequestBody InsumoRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crear(datos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InsumoResponse> actualizar(@PathVariable Long id, @Valid @RequestBody InsumoRequest datos) {
        return ResponseEntity.ok(servicio.actualizar(id, datos));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<InsumoResponse> cambiarActivo(@PathVariable Long id, @Valid @RequestBody ActivoRequest datos) {
        return ResponseEntity.ok(servicio.cambiarActivo(id, datos.getActivo()));
    }

    @GetMapping("/{id}/lotes")
    public ResponseEntity<List<LoteResponse>> listarLotes(@PathVariable Long id) {
        return ResponseEntity.ok(servicio.listarLotes(id));
    }

    @PostMapping("/{id}/lotes")
    public ResponseEntity<LoteResponse> registrarLote(@PathVariable Long id, @Valid @RequestBody LoteRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.registrarLote(id, datos));
    }
}
