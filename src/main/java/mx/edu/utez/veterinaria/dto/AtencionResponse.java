package mx.edu.utez.veterinaria.dto;

import lombok.Getter;

import mx.edu.utez.veterinaria.model.Atencion;
import mx.edu.utez.veterinaria.model.TipoAtencion;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

@Getter
public class AtencionResponse {

    private Long id;
    private String nombre;
    private TipoAtencion tipo;
    private BigDecimal precioBase;
    private Integer duracionMinutos;
    private List<EspecieResponse> especies;
    private Integer edadMinimaDias;
    private Integer intervaloDias;
    private Long insumoRequeridoId;
    private String insumoRequerido;
    private BigDecimal cantidadInsumo;
    private boolean activa;

    public static AtencionResponse from(Atencion a) {
        AtencionResponse dto = new AtencionResponse();
        dto.id = a.getId();
        dto.nombre = a.getNombre();
        dto.tipo = a.getTipo();
        dto.precioBase = a.getPrecioBase();
        dto.duracionMinutos = a.getDuracionMinutos();
        dto.especies = a.getEspecies().stream()
                .map(EspecieResponse::from)
                .sorted(Comparator.comparing(EspecieResponse::getId))
                .toList();
        dto.edadMinimaDias = a.getEdadMinimaDias();
        dto.intervaloDias = a.getIntervaloDias();
        if (a.getInsumoRequerido() != null) {
            dto.insumoRequeridoId = a.getInsumoRequerido().getId();
            dto.insumoRequerido = a.getInsumoRequerido().getNombre();
            dto.cantidadInsumo = a.getCantidadInsumo();
        }
        dto.activa = a.isActiva();
        return dto;
    }
}
