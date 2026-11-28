package mx.edu.utez.veterinaria.dto;

import lombok.Getter;

import mx.edu.utez.veterinaria.model.Especie;

@Getter
public class EspecieResponse {

    private Long id;
    private String nombre;

    public static EspecieResponse from(Especie e) {
        EspecieResponse dto = new EspecieResponse();
        dto.id = e.getId();
        dto.nombre = e.getNombre();
        return dto;
    }
}
