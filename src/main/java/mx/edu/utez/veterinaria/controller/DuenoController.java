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
@RequestMapping("/api/duenos")
public class DuenoController {

    private final DuenoService servicio;

    public DuenoController(DuenoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<List<DuenoResponse>> listar(@RequestParam(required = false) String busqueda) {
        return ResponseEntity.ok(servicio.listar(busqueda));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DuenoResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(servicio.obtener(id));
    }

    @GetMapping("/{id}/mascotas")
    public ResponseEntity<List<MascotaResponse>> listarMascotas(@PathVariable Long id) {
        return ResponseEntity.ok(servicio.listarMascotas(id));
    }

    @PostMapping
    public ResponseEntity<DuenoResponse> crear(@Valid @RequestBody DuenoRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crear(datos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DuenoResponse> actualizar(@PathVariable Long id, @Valid @RequestBody DuenoRequest datos) {
        return ResponseEntity.ok(servicio.actualizar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
