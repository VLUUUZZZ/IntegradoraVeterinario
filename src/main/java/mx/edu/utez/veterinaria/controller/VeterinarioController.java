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
@RequestMapping("/api/veterinarios")
public class VeterinarioController {

    private final VeterinarioService servicio;

    public VeterinarioController(VeterinarioService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<List<VeterinarioResponse>> listar(@RequestParam(defaultValue = "false") boolean activos) {
        return ResponseEntity.ok(servicio.listar(activos));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VeterinarioResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(servicio.obtener(id));
    }

    @PostMapping
    public ResponseEntity<VeterinarioResponse> crear(@Valid @RequestBody VeterinarioRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crear(datos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VeterinarioResponse> actualizar(@PathVariable Long id, @Valid @RequestBody VeterinarioRequest datos) {
        return ResponseEntity.ok(servicio.actualizar(id, datos));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<VeterinarioResponse> cambiarActivo(@PathVariable Long id, @Valid @RequestBody ActivoRequest datos) {
        return ResponseEntity.ok(servicio.cambiarActivo(id, datos.getActivo()));
    }
}
