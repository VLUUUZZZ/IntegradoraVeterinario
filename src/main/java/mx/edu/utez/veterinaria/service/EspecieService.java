package mx.edu.utez.veterinaria.service;

import mx.edu.utez.veterinaria.dto.EspecieRequest;
import mx.edu.utez.veterinaria.dto.EspecieResponse;
import mx.edu.utez.veterinaria.exception.ConflictoException;
import mx.edu.utez.veterinaria.exception.RecursoNoEncontradoException;
import mx.edu.utez.veterinaria.model.Especie;
import mx.edu.utez.veterinaria.repository.EspecieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EspecieService {

    private final EspecieRepository repositorio;

    public EspecieService(EspecieRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<EspecieResponse> listar() {
        return repositorio.findAll().stream().map(EspecieResponse::from).toList();
    }

    @Transactional
    public EspecieResponse crear(EspecieRequest datos) {
        if (repositorio.existsByNombreIgnoreCase(datos.getNombre().trim())) {
            throw new ConflictoException("La especie " + datos.getNombre() + " ya existe");
        }
        return EspecieResponse.from(repositorio.save(new Especie(datos.getNombre().trim())));
    }

    @Transactional
    public EspecieResponse actualizar(Long id, EspecieRequest datos) {
        Especie especie = repositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("La especie con id " + id + " no existe"));
        especie.setNombre(datos.getNombre().trim());
        return EspecieResponse.from(repositorio.save(especie));
    }
}
