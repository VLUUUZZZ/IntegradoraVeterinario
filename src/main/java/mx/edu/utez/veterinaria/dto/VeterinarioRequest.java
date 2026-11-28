package mx.edu.utez.veterinaria.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VeterinarioRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 120, message = "El nombre admite máximo 120 caracteres")
    private String nombreCompleto;

    @NotBlank(message = "La especialidad es obligatoria")
    @Size(max = 80, message = "La especialidad admite máximo 80 caracteres")
    private String especialidad;

    @Pattern(regexp = "\\d{10}", message = "El teléfono debe tener 10 dígitos")
    private String telefono;

    @Email(message = "El correo no es válido")
    private String correo;
}
