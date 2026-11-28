package mx.edu.utez.veterinaria.repository;

import mx.edu.utez.veterinaria.model.Insumo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsumoRepository extends JpaRepository<Insumo, Long> {

    boolean existsByNombreIgnoreCase(String nombre);
}
