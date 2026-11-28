package mx.edu.utez.veterinaria.repository;

import mx.edu.utez.veterinaria.model.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VeterinarioRepository extends JpaRepository<Veterinario, Long> {

    List<Veterinario> findByActivoTrue();
}
