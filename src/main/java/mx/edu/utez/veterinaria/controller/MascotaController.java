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
@RequestMapping("/api/mascotas")
public class MascotaController {

    private final MascotaService servicio;

    public MascotaController(MascotaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<List<MascotaResponse>> listar(@RequestParam(required = false) String nombre) {
        return ResponseEntity.ok(servicio.listar(nombre));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MascotaResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(servicio.obtener(id));
    }

    @PostMapping
    public ResponseEntity<MascotaResponse> crear(@Valid @RequestBody MascotaRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crear(datos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MascotaResponse> actualizar(@PathVariable Long id, @Valid @RequestBody MascotaRequest datos) {
        return ResponseEntity.ok(servicio.actualizar(id, datos));
    }
}
