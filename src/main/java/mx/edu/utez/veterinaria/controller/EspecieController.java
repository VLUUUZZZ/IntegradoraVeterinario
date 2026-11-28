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
@RequestMapping("/api/especies")
public class EspecieController {

    private final EspecieService servicio;

    public EspecieController(EspecieService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<List<EspecieResponse>> listar() {
        return ResponseEntity.ok(servicio.listar());
    }

    @PostMapping
    public ResponseEntity<EspecieResponse> crear(@Valid @RequestBody EspecieRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crear(datos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EspecieResponse> actualizar(@PathVariable Long id, @Valid @RequestBody EspecieRequest datos) {
        return ResponseEntity.ok(servicio.actualizar(id, datos));
    }
}
