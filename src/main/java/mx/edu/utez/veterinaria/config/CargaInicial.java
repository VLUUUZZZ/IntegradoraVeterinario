package mx.edu.utez.veterinaria.config;

import mx.edu.utez.veterinaria.model.*;
import mx.edu.utez.veterinaria.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Component
public class CargaInicial implements CommandLineRunner {

    private final VeterinarioRepository veterinarioRepositorio;
    private final EspecieRepository especieRepositorio;
    private final DuenoRepository duenoRepositorio;
    private final MascotaRepository mascotaRepositorio;
    private final InsumoRepository insumoRepositorio;
    private final LoteRepository loteRepositorio;
    private final AtencionRepository atencionRepositorio;

    public CargaInicial(VeterinarioRepository veterinarioRepositorio, EspecieRepository especieRepositorio,
                        DuenoRepository duenoRepositorio, MascotaRepository mascotaRepositorio,
                        InsumoRepository insumoRepositorio, LoteRepository loteRepositorio,
                        AtencionRepository atencionRepositorio) {
        this.veterinarioRepositorio = veterinarioRepositorio;
        this.especieRepositorio = especieRepositorio;
        this.duenoRepositorio = duenoRepositorio;
        this.mascotaRepositorio = mascotaRepositorio;
        this.insumoRepositorio = insumoRepositorio;
        this.loteRepositorio = loteRepositorio;
        this.atencionRepositorio = atencionRepositorio;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (especieRepositorio.count() > 0) {
            return;
        }
        Especie perro = especieRepositorio.save(new Especie("Perro"));
        Especie gato = especieRepositorio.save(new Especie("Gato"));
        especieRepositorio.save(new Especie("Conejo"));
        especieRepositorio.save(new Especie("Ave"));

        Insumo antirrabica = crearInsumo("Vacuna antirrábica", "dosis", false, BigDecimal.ZERO);
        crearLote(antirrabica, "RAB-2026-01", "20", LocalDate.now().plusMonths(8));
        Insumo gasa = crearInsumo("Gasa estéril", "pieza", true, new BigDecimal("15.00"));
        crearLote(gasa, "GAS-001", "100", LocalDate.now().plusYears(2));

        Atencion consulta = new Atencion();
        consulta.setNombre("Consulta general");
        consulta.setTipo(TipoAtencion.CONSULTA);
        consulta.setPrecioBase(new BigDecimal("350.00"));
        consulta.setDuracionMinutos(30);
        consulta.setEspecies(Set.of(perro, gato));
        atencionRepositorio.save(consulta);

        Atencion vacuna = new Atencion();
        vacuna.setNombre("Vacuna antirrábica");
        vacuna.setTipo(TipoAtencion.VACUNA);
        vacuna.setPrecioBase(new BigDecimal("250.00"));
        vacuna.setDuracionMinutos(15);
        vacuna.setEspecies(Set.of(perro, gato));
        vacuna.setEdadMinimaDias(90);
        vacuna.setIntervaloDias(365);
        vacuna.setInsumoRequerido(antirrabica);
        vacuna.setCantidadInsumo(BigDecimal.ONE);
        atencionRepositorio.save(vacuna);

        Veterinario veterinario = new Veterinario();
        veterinario.setNombreCompleto("Carlos Ramírez Soto");
        veterinario.setEspecialidad("Medicina general");
        veterinario.setTelefono("7771234567");
        veterinario.setCorreo("carlos.ramirez@veterinaria.mx");
        veterinarioRepositorio.save(veterinario);

        Dueno dueno = new Dueno();
        dueno.setNombreCompleto("María López Hernández");
        dueno.setTelefono("7779876543");
        dueno.setCorreo("maria.lopez@correo.com");
        dueno.setDireccion("Col. Centro, Cuernavaca");
        dueno.setNotas("Prefiere que le llamen por WhatsApp");
        duenoRepositorio.save(dueno);

        Mascota mascota = new Mascota();
        mascota.setNombre("Firulais");
        mascota.setEspecie(perro);
        mascota.setRaza("Mestizo");
        mascota.setSexo(Sexo.MACHO);
        mascota.setFechaNacimiento(LocalDate.now().minusYears(2));
        mascota.setSenas("Mancha blanca en el pecho");
        mascota.setDueno(dueno);
        mascotaRepositorio.save(mascota);
    }

    private Insumo crearInsumo(String nombre, String unidad, boolean cobrable, BigDecimal precio) {
        Insumo insumo = new Insumo();
        insumo.setNombre(nombre);
        insumo.setUnidad(unidad);
        insumo.setCobrable(cobrable);
        insumo.setPrecioUnitario(precio);
        return insumoRepositorio.save(insumo);
    }

    private void crearLote(Insumo insumo, String codigo, String cantidad, LocalDate caducidad) {
        Lote lote = new Lote();
        lote.setInsumo(insumo);
        lote.setCodigo(codigo);
        lote.setCantidadInicial(new BigDecimal(cantidad));
        lote.setCantidadDisponible(new BigDecimal(cantidad));
        lote.setFechaIngreso(LocalDate.now());
        lote.setFechaCaducidad(caducidad);
        loteRepositorio.save(lote);
    }
}
