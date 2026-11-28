package mx.edu.utez.veterinaria.repository;

import mx.edu.utez.veterinaria.model.Especie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EspecieRepository extends JpaRepository<Especie, Long> {

    boolean existsByNombreIgnoreCase(String nombre);
}
