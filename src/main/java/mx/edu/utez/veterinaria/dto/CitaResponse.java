package mx.edu.utez.veterinaria.dto;

import lombok.Getter;

import mx.edu.utez.veterinaria.model.Cita;
import mx.edu.utez.veterinaria.model.EstadoCita;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class CitaResponse {

    private Long id;
    private Long mascotaId;
    private String mascota;
    private String especie;
    private String dueno;
    private Long veterinarioId;
    private String veterinario;
    private LocalDateTime inicio;
    private LocalDateTime fin;
    private String motivo;
    private EstadoCita estado;
    private BigDecimal total;

    public static CitaResponse from(Cita c) {
        CitaResponse dto = new CitaResponse();
        dto.id = c.getId();
        dto.mascotaId = c.getMascota().getId();
        dto.mascota = c.getMascota().getNombre();
        dto.especie = c.getMascota().getEspecie().getNombre();
        dto.dueno = c.getMascota().getDueno().getNombreCompleto();
        dto.veterinarioId = c.getVeterinario().getId();
        dto.veterinario = c.getVeterinario().getNombreCompleto();
        dto.inicio = c.getInicio();
        dto.fin = c.getFin();
        dto.motivo = c.getMotivo();
        dto.estado = c.getEstado();
        dto.total = c.getTotal();
        return dto;
    }
}
