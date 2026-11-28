package mx.edu.utez.veterinaria.dto;

import lombok.Getter;

import mx.edu.utez.veterinaria.model.Veterinario;

@Getter
public class VeterinarioResponse {

    private Long id;
    private String nombreCompleto;
    private String especialidad;
    private String telefono;
    private String correo;
    private boolean activo;

    public static VeterinarioResponse from(Veterinario v) {
        VeterinarioResponse dto = new VeterinarioResponse();
        dto.id = v.getId();
        dto.nombreCompleto = v.getNombreCompleto();
        dto.especialidad = v.getEspecialidad();
        dto.telefono = v.getTelefono();
        dto.correo = v.getCorreo();
        dto.activo = v.isActivo();
        return dto;
    }
}
