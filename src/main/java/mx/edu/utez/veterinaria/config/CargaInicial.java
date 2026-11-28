package mx.edu.utez.veterinaria.config;

import mx.edu.utez.veterinaria.model.*;
import mx.edu.utez.veterinaria.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Component
public class CargaInicial implements CommandLineRunner {

    private final VeterinarioRepository veterinarioRepositorio;
    private final EspecieRepository especieRepositorio;
    private final DuenoRepository duenoRepositorio;
    private final MascotaRepository mascotaRepositorio;

    public CargaInicial(VeterinarioRepository veterinarioRepositorio, EspecieRepository especieRepositorio,
                        DuenoRepository duenoRepositorio, MascotaRepository mascotaRepositorio) {
        this.veterinarioRepositorio = veterinarioRepositorio;
        this.especieRepositorio = especieRepositorio;
        this.duenoRepositorio = duenoRepositorio;
        this.mascotaRepositorio = mascotaRepositorio;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (especieRepositorio.count() > 0) {
            return;
        }
        Especie perro = especieRepositorio.save(new Especie("Perro"));
        especieRepositorio.save(new Especie("Gato"));
        especieRepositorio.save(new Especie("Conejo"));
        especieRepositorio.save(new Especie("Ave"));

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
}
