package mx.edu.utez.veterinaria.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DuenoRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 120, message = "El nombre admite máximo 120 caracteres")
    private String nombreCompleto;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "\\d{10}", message = "El teléfono debe tener 10 dígitos")
    private String telefono;

    @Email(message = "El correo no es válido")
    private String correo;

    @Size(max = 200, message = "La dirección admite máximo 200 caracteres")
    private String direccion;

    @Size(max = 500, message = "Las notas admiten máximo 500 caracteres")
    private String notas;
}
