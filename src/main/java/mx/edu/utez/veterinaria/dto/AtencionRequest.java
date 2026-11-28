package mx.edu.utez.veterinaria.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import mx.edu.utez.veterinaria.model.TipoAtencion;

import java.math.BigDecimal;
import java.util.Set;

@Getter
@Setter
public class AtencionRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 120, message = "El nombre admite máximo 120 caracteres")
    private String nombre;

    @NotNull(message = "El tipo es obligatorio")
    private TipoAtencion tipo;

    @NotNull(message = "El precio base es obligatorio")
    @PositiveOrZero(message = "El precio no puede ser negativo")
    private BigDecimal precioBase;

    @NotNull(message = "La duración es obligatoria")
    @Positive(message = "La duración debe ser mayor a cero")
    private Integer duracionMinutos;

    @NotEmpty(message = "Indica al menos una especie")
    private Set<Long> especiesIds;

    @PositiveOrZero(message = "La edad mínima no puede ser negativa")
    private Integer edadMinimaDias;

    @Positive(message = "El intervalo debe ser mayor a cero")
    private Integer intervaloDias;

    private Long insumoRequeridoId;

    @Positive(message = "La cantidad de insumo debe ser mayor a cero")
    private BigDecimal cantidadInsumo;
}
