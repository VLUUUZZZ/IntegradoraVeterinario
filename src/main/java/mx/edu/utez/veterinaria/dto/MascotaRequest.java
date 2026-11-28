package mx.edu.utez.veterinaria.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import mx.edu.utez.veterinaria.model.EstadoMascota;
import mx.edu.utez.veterinaria.model.Sexo;

import java.time.LocalDate;

@Getter
@Setter
public class MascotaRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 80, message = "El nombre admite máximo 80 caracteres")
    private String nombre;

    @NotNull(message = "La especie es obligatoria")
    private Long especieId;

    @Size(max = 80, message = "La raza admite máximo 80 caracteres")
    private String raza;

    @NotNull(message = "El sexo es obligatorio")
    private Sexo sexo;

    @PastOrPresent(message = "La fecha de nacimiento no puede ser futura")
    private LocalDate fechaNacimiento;

    @PositiveOrZero(message = "La edad no puede ser negativa")
    private Integer edadAproximadaMeses;

    @Size(max = 300, message = "Las señas admiten máximo 300 caracteres")
    private String senas;

    private EstadoMascota estado;

    @NotNull(message = "El dueño es obligatorio")
    private Long duenoId;
}
