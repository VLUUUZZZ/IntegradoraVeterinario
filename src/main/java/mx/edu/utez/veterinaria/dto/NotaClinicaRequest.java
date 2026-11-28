package mx.edu.utez.veterinaria.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class NotaClinicaRequest {

    @Positive(message = "El peso debe ser mayor a cero")
    private BigDecimal pesoKg;

    @NotBlank(message = "El diagnóstico es obligatorio")
    @Size(max = 500, message = "El diagnóstico admite máximo 500 caracteres")
    private String diagnostico;

    private String indicaciones;

    private String observaciones;
}
