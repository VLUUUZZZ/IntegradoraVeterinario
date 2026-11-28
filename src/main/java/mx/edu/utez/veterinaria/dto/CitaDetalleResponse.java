package mx.edu.utez.veterinaria.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@AllArgsConstructor
public class CitaDetalleResponse {

    private CitaResponse cita;
    private List<NotaClinicaResponse> notas;
    private List<AtencionAplicadaResponse> atenciones;
    private List<UsoInsumoResponse> insumos;
    private BigDecimal importeAtenciones;
    private BigDecimal importeInsumos;
    private BigDecimal cargo;
}
