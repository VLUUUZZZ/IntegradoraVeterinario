package mx.edu.utez.veterinaria.service;

import mx.edu.utez.veterinaria.dto.CitaRequest;
import mx.edu.utez.veterinaria.dto.CitaResponse;
import mx.edu.utez.veterinaria.exception.ConflictoException;
import mx.edu.utez.veterinaria.exception.RecursoNoEncontradoException;
import mx.edu.utez.veterinaria.exception.ReglaNegocioException;
import mx.edu.utez.veterinaria.model.Cita;
import mx.edu.utez.veterinaria.model.EstadoCita;
import mx.edu.utez.veterinaria.model.Mascota;
import mx.edu.utez.veterinaria.model.Veterinario;
import mx.edu.utez.veterinaria.repository.CitaRepository;
import mx.edu.utez.veterinaria.repository.MascotaRepository;
import mx.edu.utez.veterinaria.repository.VeterinarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class CitaService {

    private static final int DURACION_DEFAULT = 30;
    private static final List<EstadoCita> ESTADOS_LIBRES = List.of(EstadoCita.CANCELADA, EstadoCita.NO_ASISTIO);

    private final CitaRepository repositorio;
    private final MascotaRepository mascotaRepositorio;
    private final VeterinarioRepository veterinarioRepositorio;

    public CitaService(CitaRepository repositorio, MascotaRepository mascotaRepositorio,
                       VeterinarioRepository veterinarioRepositorio) {
        this.repositorio = repositorio;
        this.mascotaRepositorio = mascotaRepositorio;
        this.veterinarioRepositorio = veterinarioRepositorio;
    }

    public List<CitaResponse> listar(LocalDate fecha, Long veterinarioId, Long mascotaId, EstadoCita estado) {
        List<Cita> citas = fecha == null
                ? repositorio.findAllByOrderByInicioDesc()
                : repositorio.findByInicioBetweenOrderByInicioAsc(fecha.atStartOfDay(), fecha.plusDays(1).atStartOfDay());
        return citas.stream()
                .filter(c -> veterinarioId == null || c.getVeterinario().getId().equals(veterinarioId))
                .filter(c -> mascotaId == null || c.getMascota().getId().equals(mascotaId))
                .filter(c -> estado == null || c.getEstado() == estado)
                .map(CitaResponse::from)
                .toList();
    }

    public CitaResponse obtener(Long id) {
        return CitaResponse.from(buscar(id));
    }

    @Transactional
    public CitaResponse agendar(CitaRequest datos) {
        Veterinario veterinario = buscarVeterinario(datos.getVeterinarioId());
        if (!veterinario.isActivo()) {
            throw new ReglaNegocioException("El veterinario está inactivo y no puede recibir citas nuevas");
        }
        Cita cita = new Cita();
        programar(cita, datos, veterinario);
        return CitaResponse.from(repositorio.save(cita));
    }

    @Transactional
    public CitaResponse reprogramar(Long id, CitaRequest datos) {
        Cita cita = buscar(id);
        exigirProgramada(cita, "Solo se puede reprogramar una cita programada");
        Veterinario veterinario = buscarVeterinario(datos.getVeterinarioId());
        boolean cambioVeterinario = !Objects.equals(cita.getVeterinario().getId(), veterinario.getId());
        if (cambioVeterinario && !veterinario.isActivo()) {
            throw new ReglaNegocioException("El veterinario está inactivo y no puede recibir citas nuevas");
        }
        programar(cita, datos, veterinario);
        return CitaResponse.from(repositorio.save(cita));
    }

    @Transactional
    public CitaResponse cambiarEstado(Long id, EstadoCita nuevo) {
        Cita cita = buscar(id);
        if (nuevo != EstadoCita.CANCELADA && nuevo != EstadoCita.NO_ASISTIO) {
            throw new ReglaNegocioException("Desde recepción solo se puede cancelar o marcar que no asistió");
        }
        exigirProgramada(cita, "Solo se puede cancelar o marcar inasistencia de una cita programada");
        cita.setEstado(nuevo);
        return CitaResponse.from(repositorio.save(cita));
    }

    private Cita buscar(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("La cita con id " + id + " no existe"));
    }

    private void exigirProgramada(Cita cita, String mensaje) {
        if (cita.getEstado() != EstadoCita.PROGRAMADA) {
            throw new ReglaNegocioException(mensaje + " (estado actual: " + cita.getEstado() + ")");
        }
    }

    private void programar(Cita cita, CitaRequest datos, Veterinario veterinario) {
        Mascota mascota = mascotaRepositorio.findById(datos.getMascotaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("La mascota con id " + datos.getMascotaId() + " no existe"));
        int duracion = datos.getDuracionMinutos() == null ? DURACION_DEFAULT : datos.getDuracionMinutos();
        LocalDateTime inicio = datos.getInicio();
        LocalDateTime fin = inicio.plusMinutes(duracion);

        if (repositorio.existeTraslape(veterinario.getId(), inicio, fin, ESTADOS_LIBRES, cita.getId())) {
            throw new ConflictoException("El veterinario ya tiene una cita que se traslapa con ese horario");
        }

        cita.setMascota(mascota);
        cita.setVeterinario(veterinario);
        cita.setInicio(inicio);
        cita.setFin(fin);
        cita.setMotivo(datos.getMotivo().trim());
    }

    private Veterinario buscarVeterinario(Long id) {
        return veterinarioRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El veterinario con id " + id + " no existe"));
    }
}
