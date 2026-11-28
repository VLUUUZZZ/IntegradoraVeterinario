package mx.edu.utez.veterinaria.dto;

import lombok.Getter;

import mx.edu.utez.veterinaria.model.AtencionAplicada;
import mx.edu.utez.veterinaria.model.TipoAtencion;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class AtencionAplicadaResponse {

    private Long id;
    private Long citaId;
    private Long atencionId;
    private String atencion;
    private TipoAtencion tipo;
    private BigDecimal precio;
    private LocalDateTime fechaAplicacion;

    public static AtencionAplicadaResponse from(AtencionAplicada a) {
        AtencionAplicadaResponse dto = new AtencionAplicadaResponse();
        dto.id = a.getId();
        dto.citaId = a.getCita().getId();
        dto.atencionId = a.getAtencion().getId();
        dto.atencion = a.getAtencion().getNombre();
        dto.tipo = a.getAtencion().getTipo();
        dto.precio = a.getPrecio();
        dto.fechaAplicacion = a.getFechaAplicacion();
        return dto;
    }
}
