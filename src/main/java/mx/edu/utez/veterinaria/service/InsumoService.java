package mx.edu.utez.veterinaria.service;

import mx.edu.utez.veterinaria.dto.InsumoRequest;
import mx.edu.utez.veterinaria.dto.InsumoResponse;
import mx.edu.utez.veterinaria.dto.LoteRequest;
import mx.edu.utez.veterinaria.dto.LoteResponse;
import mx.edu.utez.veterinaria.exception.ConflictoException;
import mx.edu.utez.veterinaria.exception.RecursoNoEncontradoException;
import mx.edu.utez.veterinaria.exception.ReglaNegocioException;
import mx.edu.utez.veterinaria.model.Insumo;
import mx.edu.utez.veterinaria.model.Lote;
import mx.edu.utez.veterinaria.repository.InsumoRepository;
import mx.edu.utez.veterinaria.repository.LoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class InsumoService {

    private final InsumoRepository repositorio;
    private final LoteRepository loteRepositorio;

    public InsumoService(InsumoRepository repositorio, LoteRepository loteRepositorio) {
        this.repositorio = repositorio;
        this.loteRepositorio = loteRepositorio;
    }

    public List<InsumoResponse> listar() {
        return repositorio.findAll().stream().map(this::conExistencia).toList();
    }

    public InsumoResponse obtener(Long id) {
        return conExistencia(buscar(id));
    }

    @Transactional
    public InsumoResponse crear(InsumoRequest datos) {
        if (repositorio.existsByNombreIgnoreCase(datos.getNombre().trim())) {
            throw new ConflictoException("Ya existe un insumo llamado " + datos.getNombre());
        }
        Insumo insumo = new Insumo();
        llenar(insumo, datos);
        return conExistencia(repositorio.save(insumo));
    }

    @Transactional
    public InsumoResponse actualizar(Long id, InsumoRequest datos) {
        Insumo insumo = buscar(id);
        llenar(insumo, datos);
        return conExistencia(repositorio.save(insumo));
    }

    @Transactional
    public InsumoResponse cambiarActivo(Long id, boolean activo) {
        Insumo insumo = buscar(id);
        insumo.setActivo(activo);
        return conExistencia(repositorio.save(insumo));
    }

    public List<LoteResponse> listarLotes(Long insumoId) {
        buscar(insumoId);
        return loteRepositorio.findByInsumoIdOrderByFechaCaducidadAsc(insumoId).stream()
                .map(LoteResponse::from)
                .toList();
    }

    @Transactional
    public LoteResponse registrarLote(Long insumoId, LoteRequest datos) {
        Insumo insumo = buscar(insumoId);
        LocalDate fechaIngreso = datos.getFechaIngreso() == null ? LocalDate.now() : datos.getFechaIngreso();
        if (datos.getFechaCaducidad().isBefore(fechaIngreso)) {
            throw new ReglaNegocioException("La fecha de caducidad no puede ser anterior a la fecha de ingreso");
        }
        if (loteRepositorio.existsByInsumoIdAndCodigoIgnoreCase(insumoId, datos.getCodigo().trim())) {
            throw new ConflictoException("El lote " + datos.getCodigo() + " ya está registrado para este insumo");
        }
        Lote lote = new Lote();
        lote.setInsumo(insumo);
        lote.setCodigo(datos.getCodigo().trim());
        lote.setCantidadInicial(datos.getCantidad());
        lote.setCantidadDisponible(datos.getCantidad());
        lote.setFechaIngreso(fechaIngreso);
        lote.setFechaCaducidad(datos.getFechaCaducidad());
        return LoteResponse.from(loteRepositorio.save(lote));
    }

    private Insumo buscar(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El insumo con id " + id + " no existe"));
    }

    private void llenar(Insumo insumo, InsumoRequest datos) {
        BigDecimal precio = datos.getPrecioUnitario() == null ? BigDecimal.ZERO : datos.getPrecioUnitario();
        if (datos.getCobrable() && precio.signum() == 0) {
            throw new ReglaNegocioException("Un insumo que se cobra necesita precio unitario");
        }
        insumo.setNombre(datos.getNombre().trim());
        insumo.setUnidad(datos.getUnidad().trim());
        insumo.setCobrable(datos.getCobrable());
        insumo.setPrecioUnitario(precio);
    }

    private InsumoResponse conExistencia(Insumo insumo) {
        BigDecimal vigente = BigDecimal.ZERO;
        BigDecimal caducada = BigDecimal.ZERO;
        for (Lote lote : loteRepositorio.findByInsumoIdOrderByFechaCaducidadAsc(insumo.getId())) {
            if (lote.isCaducado()) {
                caducada = caducada.add(lote.getCantidadDisponible());
            } else {
                vigente = vigente.add(lote.getCantidadDisponible());
            }
        }
        return InsumoResponse.from(insumo, vigente, caducada);
    }
}
