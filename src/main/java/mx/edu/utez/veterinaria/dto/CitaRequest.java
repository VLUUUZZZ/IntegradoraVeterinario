package mx.edu.utez.veterinaria.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CitaRequest {

    @NotNull(message = "La mascota es obligatoria")
    private Long mascotaId;

    @NotNull(message = "El veterinario es obligatorio")
    private Long veterinarioId;

    @NotNull(message = "La fecha y hora son obligatorias")
    private LocalDateTime inicio;

    @Min(value = 5, message = "La duración mínima es de 5 minutos")
    private Integer duracionMinutos;

    @NotBlank(message = "El motivo es obligatorio")
    @Size(max = 300, message = "El motivo admite máximo 300 caracteres")
    private String motivo;
}
