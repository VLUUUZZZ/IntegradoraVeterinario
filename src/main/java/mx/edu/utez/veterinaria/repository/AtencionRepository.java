package mx.edu.utez.veterinaria.repository;

import mx.edu.utez.veterinaria.model.Atencion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AtencionRepository extends JpaRepository<Atencion, Long> {

    List<Atencion> findByActivaTrue();

    boolean existsByNombreIgnoreCase(String nombre);
}
