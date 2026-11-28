package mx.edu.utez.veterinaria.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class InsumoRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 120, message = "El nombre admite máximo 120 caracteres")
    private String nombre;

    @NotBlank(message = "La unidad es obligatoria")
    @Size(max = 30, message = "La unidad admite máximo 30 caracteres")
    private String unidad;

    @NotNull(message = "Indica si el insumo se cobra")
    private Boolean cobrable;

    @PositiveOrZero(message = "El precio no puede ser negativo")
    private BigDecimal precioUnitario;
}
