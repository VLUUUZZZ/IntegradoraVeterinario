package mx.edu.utez.veterinaria.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ActivoRequest {

    @NotNull(message = "Indica si queda activo")
    private Boolean activo;
}
