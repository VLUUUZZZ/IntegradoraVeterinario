package mx.edu.utez.veterinaria.service;

import mx.edu.utez.veterinaria.dto.MascotaRequest;
import mx.edu.utez.veterinaria.dto.MascotaResponse;
import mx.edu.utez.veterinaria.exception.RecursoNoEncontradoException;
import mx.edu.utez.veterinaria.exception.ReglaNegocioException;
import mx.edu.utez.veterinaria.model.Dueno;
import mx.edu.utez.veterinaria.model.Especie;
import mx.edu.utez.veterinaria.model.EstadoMascota;
import mx.edu.utez.veterinaria.model.Mascota;
import mx.edu.utez.veterinaria.repository.DuenoRepository;
import mx.edu.utez.veterinaria.repository.EspecieRepository;
import mx.edu.utez.veterinaria.repository.MascotaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class MascotaService {

    private final MascotaRepository repositorio;
    private final DuenoRepository duenoRepositorio;
    private final EspecieRepository especieRepositorio;

    public MascotaService(MascotaRepository repositorio, DuenoRepository duenoRepositorio,
                          EspecieRepository especieRepositorio) {
        this.repositorio = repositorio;
        this.duenoRepositorio = duenoRepositorio;
        this.especieRepositorio = especieRepositorio;
    }

    public List<MascotaResponse> listar(String nombre) {
        List<Mascota> mascotas = nombre == null || nombre.isBlank()
                ? repositorio.findAll()
                : repositorio.findByNombreContainingIgnoreCase(nombre.trim());
        return mascotas.stream().map(MascotaResponse::from).toList();
    }

    public MascotaResponse obtener(Long id) {
        return MascotaResponse.from(buscar(id));
    }

    @Transactional
    public MascotaResponse crear(MascotaRequest datos) {
        Mascota mascota = new Mascota();
        llenar(mascota, datos);
        return MascotaResponse.from(repositorio.save(mascota));
    }

    @Transactional
    public MascotaResponse actualizar(Long id, MascotaRequest datos) {
        Mascota mascota = buscar(id);
        llenar(mascota, datos);
        return MascotaResponse.from(repositorio.save(mascota));
    }

    private Mascota buscar(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("La mascota con id " + id + " no existe"));
    }

    private void llenar(Mascota mascota, MascotaRequest datos) {
        Dueno dueno = duenoRepositorio.findById(datos.getDuenoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("El dueño con id " + datos.getDuenoId() + " no existe"));
        Especie especie = especieRepositorio.findById(datos.getEspecieId())
                .orElseThrow(() -> new RecursoNoEncontradoException("La especie con id " + datos.getEspecieId() + " no existe"));

        if (datos.getFechaNacimiento() != null) {
            mascota.setFechaNacimiento(datos.getFechaNacimiento());
            mascota.setFechaEstimada(false);
        } else if (datos.getEdadAproximadaMeses() != null) {
            mascota.setFechaNacimiento(LocalDate.now().minusMonths(datos.getEdadAproximadaMeses()));
            mascota.setFechaEstimada(true);
        } else {
            throw new ReglaNegocioException("Indica la fecha de nacimiento o la edad aproximada en meses");
        }

        mascota.setNombre(datos.getNombre().trim());
        mascota.setEspecie(especie);
        mascota.setRaza(datos.getRaza());
        mascota.setSexo(datos.getSexo());
        mascota.setSenas(datos.getSenas());
        mascota.setEstado(datos.getEstado() == null ? EstadoMascota.ACTIVA : datos.getEstado());
        mascota.setDueno(dueno);
    }
}
