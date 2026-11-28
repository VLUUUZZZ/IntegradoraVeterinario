package mx.edu.utez.veterinaria.dto;

import lombok.Getter;

import mx.edu.utez.veterinaria.model.UsoInsumo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class UsoInsumoResponse {

    private Long id;
    private Long citaId;
    private Long atencionAplicadaId;
    private Long loteId;
    private String lote;
    private String insumo;
    private String unidad;
    private BigDecimal cantidad;
    private BigDecimal importe;
    private LocalDateTime fechaUso;

    public static UsoInsumoResponse from(UsoInsumo u) {
        UsoInsumoResponse dto = new UsoInsumoResponse();
        dto.id = u.getId();
        dto.citaId = u.getCita().getId();
        dto.atencionAplicadaId = u.getAtencionAplicada() == null ? null : u.getAtencionAplicada().getId();
        dto.loteId = u.getLote().getId();
        dto.lote = u.getLote().getCodigo();
        dto.insumo = u.getLote().getInsumo().getNombre();
        dto.unidad = u.getLote().getInsumo().getUnidad();
        dto.cantidad = u.getCantidad();
        dto.importe = u.getImporte();
        dto.fechaUso = u.getFechaUso();
        return dto;
    }
}
