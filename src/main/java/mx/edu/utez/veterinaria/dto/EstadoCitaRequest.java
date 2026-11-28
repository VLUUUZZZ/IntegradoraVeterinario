package mx.edu.utez.veterinaria.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import mx.edu.utez.veterinaria.model.EstadoCita;

@Getter
@Setter
public class EstadoCitaRequest {

    @NotNull(message = "El estado es obligatorio")
    private EstadoCita estado;
}
