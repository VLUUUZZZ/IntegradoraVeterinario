package mx.edu.utez.veterinaria.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AtencionAplicadaRequest {

    @NotNull(message = "La atención es obligatoria")
    private Long atencionId;

    private Long loteId;
}
