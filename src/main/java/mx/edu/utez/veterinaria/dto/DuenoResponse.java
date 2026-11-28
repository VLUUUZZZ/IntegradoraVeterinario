package mx.edu.utez.veterinaria.dto;

import lombok.Getter;

import mx.edu.utez.veterinaria.model.Dueno;

@Getter
public class DuenoResponse {

    private Long id;
    private String nombreCompleto;
    private String telefono;
    private String correo;
    private String direccion;
    private String notas;

    public static DuenoResponse from(Dueno d) {
        DuenoResponse dto = new DuenoResponse();
        dto.id = d.getId();
        dto.nombreCompleto = d.getNombreCompleto();
        dto.telefono = d.getTelefono();
        dto.correo = d.getCorreo();
        dto.direccion = d.getDireccion();
        dto.notas = d.getNotas();
        return dto;
    }
}
