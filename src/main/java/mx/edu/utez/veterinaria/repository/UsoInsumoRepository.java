package mx.edu.utez.veterinaria.repository;

import mx.edu.utez.veterinaria.model.UsoInsumo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsoInsumoRepository extends JpaRepository<UsoInsumo, Long> {

    List<UsoInsumo> findByCitaIdOrderByFechaUsoAsc(Long citaId);
}
