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
@RequestMapping("/api/atenciones")
public class AtencionController {

    private final AtencionService servicio;

    public AtencionController(AtencionService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<List<AtencionResponse>> listar(@RequestParam(defaultValue = "false") boolean activas,
                                                         @RequestParam(required = false) Long especieId) {
        return ResponseEntity.ok(servicio.listar(activas, especieId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AtencionResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(servicio.obtener(id));
    }

    @PostMapping
    public ResponseEntity<AtencionResponse> crear(@Valid @RequestBody AtencionRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crear(datos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AtencionResponse> actualizar(@PathVariable Long id, @Valid @RequestBody AtencionRequest datos) {
        return ResponseEntity.ok(servicio.actualizar(id, datos));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AtencionResponse> cambiarActiva(@PathVariable Long id, @Valid @RequestBody ActivoRequest datos) {
        return ResponseEntity.ok(servicio.cambiarActiva(id, datos.getActivo()));
    }
}
