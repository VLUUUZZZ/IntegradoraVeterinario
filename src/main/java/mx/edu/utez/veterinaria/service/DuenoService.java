package mx.edu.utez.veterinaria.service;

import mx.edu.utez.veterinaria.dto.DuenoRequest;
import mx.edu.utez.veterinaria.dto.DuenoResponse;
import mx.edu.utez.veterinaria.dto.MascotaResponse;
import mx.edu.utez.veterinaria.exception.ConflictoException;
import mx.edu.utez.veterinaria.exception.RecursoNoEncontradoException;
import mx.edu.utez.veterinaria.model.Dueno;
import mx.edu.utez.veterinaria.repository.DuenoRepository;
import mx.edu.utez.veterinaria.repository.MascotaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DuenoService {

    private final DuenoRepository repositorio;
    private final MascotaRepository mascotaRepositorio;

    public DuenoService(DuenoRepository repositorio, MascotaRepository mascotaRepositorio) {
        this.repositorio = repositorio;
        this.mascotaRepositorio = mascotaRepositorio;
    }

    public List<DuenoResponse> listar(String busqueda) {
        List<Dueno> duenos = busqueda == null || busqueda.isBlank()
                ? repositorio.findAll()
                : repositorio.findByNombreCompletoContainingIgnoreCaseOrTelefonoContaining(busqueda.trim(), busqueda.trim());
        return duenos.stream().map(DuenoResponse::from).toList();
    }

    public DuenoResponse obtener(Long id) {
        return DuenoResponse.from(buscar(id));
    }

    public List<MascotaResponse> listarMascotas(Long duenoId) {
        buscar(duenoId);
        return mascotaRepositorio.findByDuenoId(duenoId).stream().map(MascotaResponse::from).toList();
    }

    @Transactional
    public DuenoResponse crear(DuenoRequest datos) {
        Dueno dueno = new Dueno();
        llenar(dueno, datos);
        return DuenoResponse.from(repositorio.save(dueno));
    }

    @Transactional
    public DuenoResponse actualizar(Long id, DuenoRequest datos) {
        Dueno dueno = buscar(id);
        llenar(dueno, datos);
        return DuenoResponse.from(repositorio.save(dueno));
    }

    @Transactional
    public void eliminar(Long id) {
        Dueno dueno = buscar(id);
        if (mascotaRepositorio.existsByDuenoId(id)) {
            throw new ConflictoException("No se puede eliminar un dueño que tiene mascotas registradas");
        }
        repositorio.delete(dueno);
    }

    private Dueno buscar(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El dueño con id " + id + " no existe"));
    }

    private void llenar(Dueno dueno, DuenoRequest datos) {
        dueno.setNombreCompleto(datos.getNombreCompleto().trim());
        dueno.setTelefono(datos.getTelefono().trim());
        dueno.setCorreo(datos.getCorreo());
        dueno.setDireccion(datos.getDireccion());
        dueno.setNotas(datos.getNotas());
    }
}
