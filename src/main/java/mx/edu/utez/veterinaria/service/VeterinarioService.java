package mx.edu.utez.veterinaria.service;

import mx.edu.utez.veterinaria.dto.VeterinarioRequest;
import mx.edu.utez.veterinaria.dto.VeterinarioResponse;
import mx.edu.utez.veterinaria.exception.RecursoNoEncontradoException;
import mx.edu.utez.veterinaria.model.Veterinario;
import mx.edu.utez.veterinaria.repository.VeterinarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VeterinarioService {

    private final VeterinarioRepository repositorio;

    public VeterinarioService(VeterinarioRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<VeterinarioResponse> listar(boolean soloActivos) {
        List<Veterinario> veterinarios = soloActivos ? repositorio.findByActivoTrue() : repositorio.findAll();
        return veterinarios.stream().map(VeterinarioResponse::from).toList();
    }

    public VeterinarioResponse obtener(Long id) {
        return VeterinarioResponse.from(buscar(id));
    }

    @Transactional
    public VeterinarioResponse crear(VeterinarioRequest datos) {
        Veterinario veterinario = new Veterinario();
        llenar(veterinario, datos);
        return VeterinarioResponse.from(repositorio.save(veterinario));
    }

    @Transactional
    public VeterinarioResponse actualizar(Long id, VeterinarioRequest datos) {
        Veterinario veterinario = buscar(id);
        llenar(veterinario, datos);
        return VeterinarioResponse.from(repositorio.save(veterinario));
    }

    @Transactional
    public VeterinarioResponse cambiarActivo(Long id, boolean activo) {
        Veterinario veterinario = buscar(id);
        veterinario.setActivo(activo);
        return VeterinarioResponse.from(repositorio.save(veterinario));
    }

    private Veterinario buscar(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El veterinario con id " + id + " no existe"));
    }

    private void llenar(Veterinario veterinario, VeterinarioRequest datos) {
        veterinario.setNombreCompleto(datos.getNombreCompleto().trim());
        veterinario.setEspecialidad(datos.getEspecialidad().trim());
        veterinario.setTelefono(datos.getTelefono());
        veterinario.setCorreo(datos.getCorreo());
    }
}
