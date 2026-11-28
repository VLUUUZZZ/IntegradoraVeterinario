package mx.edu.utez.veterinaria.repository;

import mx.edu.utez.veterinaria.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota, Long> {

    List<Mascota> findByDuenoId(Long duenoId);

    List<Mascota> findByNombreContainingIgnoreCase(String nombre);

    boolean existsByDuenoId(Long duenoId);
}
