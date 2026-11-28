package mx.edu.utez.veterinaria.dto;

import lombok.Getter;

import mx.edu.utez.veterinaria.model.Insumo;

import java.math.BigDecimal;

@Getter
public class InsumoResponse {

    private Long id;
    private String nombre;
    private String unidad;
    private boolean cobrable;
    private BigDecimal precioUnitario;
    private boolean activo;
    private BigDecimal existenciaVigente;
    private BigDecimal existenciaCaducada;

    public static InsumoResponse from(Insumo i, BigDecimal existenciaVigente, BigDecimal existenciaCaducada) {
        InsumoResponse dto = new InsumoResponse();
        dto.id = i.getId();
        dto.nombre = i.getNombre();
        dto.unidad = i.getUnidad();
        dto.cobrable = i.isCobrable();
        dto.precioUnitario = i.getPrecioUnitario();
        dto.activo = i.isActivo();
        dto.existenciaVigente = existenciaVigente;
        dto.existenciaCaducada = existenciaCaducada;
        return dto;
    }
}
