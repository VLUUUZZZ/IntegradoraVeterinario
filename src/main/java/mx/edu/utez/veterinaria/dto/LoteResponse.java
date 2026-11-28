package mx.edu.utez.veterinaria.dto;

import lombok.Getter;

import mx.edu.utez.veterinaria.model.Lote;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
public class LoteResponse {

    private Long id;
    private Long insumoId;
    private String insumo;
    private String codigo;
    private BigDecimal cantidadInicial;
    private BigDecimal cantidadDisponible;
    private LocalDate fechaIngreso;
    private LocalDate fechaCaducidad;
    private boolean caducado;

    public static LoteResponse from(Lote l) {
        LoteResponse dto = new LoteResponse();
        dto.id = l.getId();
        dto.insumoId = l.getInsumo().getId();
        dto.insumo = l.getInsumo().getNombre();
        dto.codigo = l.getCodigo();
        dto.cantidadInicial = l.getCantidadInicial();
        dto.cantidadDisponible = l.getCantidadDisponible();
        dto.fechaIngreso = l.getFechaIngreso();
        dto.fechaCaducidad = l.getFechaCaducidad();
        dto.caducado = l.isCaducado();
        return dto;
    }
}
