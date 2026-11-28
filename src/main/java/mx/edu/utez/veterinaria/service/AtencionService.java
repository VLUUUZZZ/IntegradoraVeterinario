package mx.edu.utez.veterinaria.service;

import mx.edu.utez.veterinaria.dto.AtencionRequest;
import mx.edu.utez.veterinaria.dto.AtencionResponse;
import mx.edu.utez.veterinaria.exception.ConflictoException;
import mx.edu.utez.veterinaria.exception.RecursoNoEncontradoException;
import mx.edu.utez.veterinaria.exception.ReglaNegocioException;
import mx.edu.utez.veterinaria.model.Atencion;
import mx.edu.utez.veterinaria.model.Especie;
import mx.edu.utez.veterinaria.model.Insumo;
import mx.edu.utez.veterinaria.repository.AtencionRepository;
import mx.edu.utez.veterinaria.repository.EspecieRepository;
import mx.edu.utez.veterinaria.repository.InsumoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Service
public class AtencionService {

    private final AtencionRepository repositorio;
    private final EspecieRepository especieRepositorio;
    private final InsumoRepository insumoRepositorio;

    public AtencionService(AtencionRepository repositorio, EspecieRepository especieRepositorio,
                           InsumoRepository insumoRepositorio) {
        this.repositorio = repositorio;
        this.especieRepositorio = especieRepositorio;
        this.insumoRepositorio = insumoRepositorio;
    }

    public List<AtencionResponse> listar(boolean soloActivas, Long especieId) {
        List<Atencion> atenciones = soloActivas ? repositorio.findByActivaTrue() : repositorio.findAll();
        return atenciones.stream()
                .filter(a -> especieId == null || a.getEspecies().stream().anyMatch(e -> e.getId().equals(especieId)))
                .map(AtencionResponse::from)
                .toList();
    }

    public AtencionResponse obtener(Long id) {
        return AtencionResponse.from(buscar(id));
    }

    @Transactional
    public AtencionResponse crear(AtencionRequest datos) {
        if (repositorio.existsByNombreIgnoreCase(datos.getNombre().trim())) {
            throw new ConflictoException("Ya existe una atención llamada " + datos.getNombre());
        }
        Atencion atencion = new Atencion();
        llenar(atencion, datos);
        return AtencionResponse.from(repositorio.save(atencion));
    }

    @Transactional
    public AtencionResponse actualizar(Long id, AtencionRequest datos) {
        Atencion atencion = buscar(id);
        llenar(atencion, datos);
        return AtencionResponse.from(repositorio.save(atencion));
    }

    @Transactional
    public AtencionResponse cambiarActiva(Long id, boolean activa) {
        Atencion atencion = buscar(id);
        atencion.setActiva(activa);
        return AtencionResponse.from(repositorio.save(atencion));
    }

    private Atencion buscar(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("La atención con id " + id + " no existe"));
    }

    private void llenar(Atencion atencion, AtencionRequest datos) {
        List<Especie> especies = especieRepositorio.findAllById(datos.getEspeciesIds());
        if (especies.size() != datos.getEspeciesIds().size()) {
            throw new RecursoNoEncontradoException("Una o más especies no existen");
        }

        atencion.setNombre(datos.getNombre().trim());
        atencion.setTipo(datos.getTipo());
        atencion.setPrecioBase(datos.getPrecioBase());
        atencion.setDuracionMinutos(datos.getDuracionMinutos());
        atencion.setEspecies(new HashSet<>(especies));
        atencion.setEdadMinimaDias(datos.getEdadMinimaDias());
        atencion.setIntervaloDias(datos.getIntervaloDias());

        if (datos.getInsumoRequeridoId() == null) {
            atencion.setInsumoRequerido(null);
            atencion.setCantidadInsumo(null);
            return;
        }
        if (datos.getCantidadInsumo() == null) {
            throw new ReglaNegocioException("Indica cuánto insumo consume la atención");
        }
        Insumo insumo = insumoRepositorio.findById(datos.getInsumoRequeridoId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "El insumo con id " + datos.getInsumoRequeridoId() + " no existe"));
        atencion.setInsumoRequerido(insumo);
        atencion.setCantidadInsumo(datos.getCantidadInsumo());
    }
}
