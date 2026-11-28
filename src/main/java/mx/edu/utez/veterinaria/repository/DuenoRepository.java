package mx.edu.utez.veterinaria.repository;

import mx.edu.utez.veterinaria.model.Dueno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DuenoRepository extends JpaRepository<Dueno, Long> {

    List<Dueno> findByNombreCompletoContainingIgnoreCaseOrTelefonoContaining(String nombre, String telefono);
}
