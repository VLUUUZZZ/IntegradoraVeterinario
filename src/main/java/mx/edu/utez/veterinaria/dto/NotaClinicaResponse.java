package mx.edu.utez.veterinaria.dto;

import lombok.Getter;

import mx.edu.utez.veterinaria.model.NotaClinica;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class NotaClinicaResponse {

    private Long id;
    private Long citaId;
    private BigDecimal pesoKg;
    private String diagnostico;
    private String indicaciones;
    private String observaciones;
    private LocalDateTime fechaRegistro;

    public static NotaClinicaResponse from(NotaClinica n) {
        NotaClinicaResponse dto = new NotaClinicaResponse();
        dto.id = n.getId();
        dto.citaId = n.getCita().getId();
        dto.pesoKg = n.getPesoKg();
        dto.diagnostico = n.getDiagnostico();
        dto.indicaciones = n.getIndicaciones();
        dto.observaciones = n.getObservaciones();
        dto.fechaRegistro = n.getFechaRegistro();
        return dto;
    }
}
