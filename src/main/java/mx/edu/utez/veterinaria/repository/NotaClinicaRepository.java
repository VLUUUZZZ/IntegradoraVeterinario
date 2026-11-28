package mx.edu.utez.veterinaria.repository;

import mx.edu.utez.veterinaria.model.NotaClinica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotaClinicaRepository extends JpaRepository<NotaClinica, Long> {

    List<NotaClinica> findByCitaIdOrderByFechaRegistroAsc(Long citaId);
}
