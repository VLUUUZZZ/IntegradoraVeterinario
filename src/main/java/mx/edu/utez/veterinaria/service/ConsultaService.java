package mx.edu.utez.veterinaria.service;

import mx.edu.utez.veterinaria.dto.AtencionAplicadaRequest;
import mx.edu.utez.veterinaria.dto.AtencionAplicadaResponse;
import mx.edu.utez.veterinaria.dto.NotaClinicaRequest;
import mx.edu.utez.veterinaria.dto.NotaClinicaResponse;
import mx.edu.utez.veterinaria.dto.UsoInsumoRequest;
import mx.edu.utez.veterinaria.dto.UsoInsumoResponse;
import mx.edu.utez.veterinaria.exception.RecursoNoEncontradoException;
import mx.edu.utez.veterinaria.exception.ReglaNegocioException;
import mx.edu.utez.veterinaria.model.*;
import mx.edu.utez.veterinaria.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class ConsultaService {

    private final CitaService citaService;
    private final NotaClinicaRepository notaRepositorio;
    private final AtencionRepository atencionRepositorio;
    private final AtencionAplicadaRepository atencionAplicadaRepositorio;
    private final LoteRepository loteRepositorio;
    private final UsoInsumoRepository usoInsumoRepositorio;

    public ConsultaService(CitaService citaService, NotaClinicaRepository notaRepositorio,
                           AtencionRepository atencionRepositorio, AtencionAplicadaRepository atencionAplicadaRepositorio,
                           LoteRepository loteRepositorio, UsoInsumoRepository usoInsumoRepositorio) {
        this.citaService = citaService;
        this.notaRepositorio = notaRepositorio;
        this.atencionRepositorio = atencionRepositorio;
        this.atencionAplicadaRepositorio = atencionAplicadaRepositorio;
        this.loteRepositorio = loteRepositorio;
        this.usoInsumoRepositorio = usoInsumoRepositorio;
    }

    @Transactional
    public NotaClinicaResponse registrarNota(Long citaId, NotaClinicaRequest datos) {
        Cita cita = citaEnAtencion(citaId);
        NotaClinica nota = new NotaClinica();
        nota.setCita(cita);
        nota.setMascota(cita.getMascota());
        nota.setPesoKg(datos.getPesoKg());
        nota.setDiagnostico(datos.getDiagnostico().trim());
        nota.setIndicaciones(datos.getIndicaciones());
        nota.setObservaciones(datos.getObservaciones());
        nota.setFechaRegistro(LocalDateTime.now());
        return NotaClinicaResponse.from(notaRepositorio.save(nota));
    }

    @Transactional
    public AtencionAplicadaResponse aplicarAtencion(Long citaId, AtencionAplicadaRequest datos) {
        Cita cita = citaEnAtencion(citaId);
        Mascota mascota = cita.getMascota();
        Atencion atencion = atencionRepositorio.findById(datos.getAtencionId())
                .orElseThrow(() -> new RecursoNoEncontradoException("La atención con id " + datos.getAtencionId() + " no existe"));

        if (!atencion.isActiva()) {
            throw new ReglaNegocioException("La atención " + atencion.getNombre() + " está inactiva");
        }
        validarEspecie(atencion, mascota);
        validarEdadMinima(atencion, mascota);
        validarIntervalo(atencion, mascota);

        Lote lote = null;
        if (atencion.getInsumoRequerido() != null) {
            lote = elegirLote(atencion, datos.getLoteId());
        }

        AtencionAplicada aplicada = new AtencionAplicada();
        aplicada.setCita(cita);
        aplicada.setMascota(mascota);
        aplicada.setAtencion(atencion);
        aplicada.setPrecio(atencion.getPrecioBase());
        aplicada.setFechaAplicacion(LocalDateTime.now());
        aplicada = atencionAplicadaRepositorio.save(aplicada);

        if (lote != null) {
            descontar(cita, lote, atencion.getCantidadInsumo(), aplicada);
        }
        return AtencionAplicadaResponse.from(aplicada);
    }

    @Transactional
    public UsoInsumoResponse registrarUsoInsumo(Long citaId, UsoInsumoRequest datos) {
        Cita cita = citaEnAtencion(citaId);
        Lote lote = buscarLote(datos.getLoteId());
        return UsoInsumoResponse.from(descontar(cita, lote, datos.getCantidad(), null));
    }

    private Cita citaEnAtencion(Long citaId) {
        Cita cita = citaService.buscar(citaId);
        citaService.exigirEstado(cita, EstadoCita.EN_ATENCION, "La cita debe estar en atención");
        return cita;
    }

    private void validarEspecie(Atencion atencion, Mascota mascota) {
        boolean permitida = atencion.getEspecies().stream()
                .anyMatch(especie -> especie.getId().equals(mascota.getEspecie().getId()));
        if (!permitida) {
            throw new ReglaNegocioException("La atención " + atencion.getNombre()
                    + " no aplica para la especie " + mascota.getEspecie().getNombre());
        }
    }

    private void validarEdadMinima(Atencion atencion, Mascota mascota) {
        if (atencion.getEdadMinimaDias() == null) {
            return;
        }
        long edad = ChronoUnit.DAYS.between(mascota.getFechaNacimiento(), LocalDate.now());
        if (edad < atencion.getEdadMinimaDias()) {
            throw new ReglaNegocioException("La mascota tiene " + edad + " días y la atención "
                    + atencion.getNombre() + " pide al menos " + atencion.getEdadMinimaDias());
        }
    }

    private void validarIntervalo(Atencion atencion, Mascota mascota) {
        if (atencion.getIntervaloDias() == null) {
            return;
        }
        Optional<AtencionAplicada> ultima = atencionAplicadaRepositorio
                .findTopByMascotaIdAndAtencionIdOrderByFechaAplicacionDesc(mascota.getId(), atencion.getId());
        if (ultima.isEmpty()) {
            return;
        }
        long dias = ChronoUnit.DAYS.between(ultima.get().getFechaAplicacion().toLocalDate(), LocalDate.now());
        if (dias < atencion.getIntervaloDias()) {
            throw new ReglaNegocioException("Aún no toca la siguiente aplicación de " + atencion.getNombre()
                    + ": la última fue hace " + dias + " días y faltan " + (atencion.getIntervaloDias() - dias));
        }
    }

    private Lote elegirLote(Atencion atencion, Long loteId) {
        Insumo insumo = atencion.getInsumoRequerido();
        if (loteId != null) {
            Lote lote = buscarLote(loteId);
            if (!lote.getInsumo().getId().equals(insumo.getId())) {
                throw new ReglaNegocioException("La atención " + atencion.getNombre() + " necesita un lote de " + insumo.getNombre());
            }
            return lote;
        }
        List<Lote> vigentes = loteRepositorio
                .findByInsumoIdAndCantidadDisponibleGreaterThanEqualAndFechaCaducidadGreaterThanEqualOrderByFechaCaducidadAsc(
                        insumo.getId(), atencion.getCantidadInsumo(), LocalDate.now());
        if (vigentes.isEmpty()) {
            throw new ReglaNegocioException("No hay un lote vigente con existencia suficiente de "
                    + insumo.getNombre() + ", así que no se puede registrar la atención");
        }
        return vigentes.get(0);
    }

    private UsoInsumo descontar(Cita cita, Lote lote, BigDecimal cantidad, AtencionAplicada aplicada) {
        if (lote.isCaducado()) {
            throw new ReglaNegocioException("El lote " + lote.getCodigo() + " caducó el " + lote.getFechaCaducidad());
        }
        if (lote.getCantidadDisponible().compareTo(cantidad) < 0) {
            throw new ReglaNegocioException("El lote " + lote.getCodigo() + " solo tiene "
                    + lote.getCantidadDisponible() + " " + lote.getInsumo().getUnidad());
        }
        lote.setCantidadDisponible(lote.getCantidadDisponible().subtract(cantidad));
        loteRepositorio.save(lote);

        Insumo insumo = lote.getInsumo();
        UsoInsumo uso = new UsoInsumo();
        uso.setCita(cita);
        uso.setAtencionAplicada(aplicada);
        uso.setLote(lote);
        uso.setCantidad(cantidad);
        uso.setImporte(insumo.isCobrable() ? insumo.getPrecioUnitario().multiply(cantidad) : BigDecimal.ZERO);
        uso.setFechaUso(LocalDateTime.now());
        return usoInsumoRepositorio.save(uso);
    }

    private Lote buscarLote(Long loteId) {
        return loteRepositorio.findById(loteId)
                .orElseThrow(() -> new RecursoNoEncontradoException("El lote con id " + loteId + " no existe"));
    }
}
