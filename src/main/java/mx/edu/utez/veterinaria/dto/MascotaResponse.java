package mx.edu.utez.veterinaria.dto;

import lombok.Getter;

import mx.edu.utez.veterinaria.model.EstadoMascota;
import mx.edu.utez.veterinaria.model.Mascota;
import mx.edu.utez.veterinaria.model.Sexo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Getter
public class MascotaResponse {

    private Long id;
    private String nombre;
    private Long especieId;
    private String especie;
    private String raza;
    private Sexo sexo;
    private LocalDate fechaNacimiento;
    private boolean fechaEstimada;
    private long edadDias;
    private String senas;
    private EstadoMascota estado;
    private Long duenoId;
    private String dueno;

    public static MascotaResponse from(Mascota m) {
        MascotaResponse dto = new MascotaResponse();
        dto.id = m.getId();
        dto.nombre = m.getNombre();
        dto.especieId = m.getEspecie().getId();
        dto.especie = m.getEspecie().getNombre();
        dto.raza = m.getRaza();
        dto.sexo = m.getSexo();
        dto.fechaNacimiento = m.getFechaNacimiento();
        dto.fechaEstimada = m.isFechaEstimada();
        dto.edadDias = ChronoUnit.DAYS.between(m.getFechaNacimiento(), LocalDate.now());
        dto.senas = m.getSenas();
        dto.estado = m.getEstado();
        dto.duenoId = m.getDueno().getId();
        dto.dueno = m.getDueno().getNombreCompleto();
        return dto;
    }
}
