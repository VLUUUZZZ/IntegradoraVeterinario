package mx.edu.utez.veterinaria.repository;

import mx.edu.utez.veterinaria.model.AtencionAplicada;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AtencionAplicadaRepository extends JpaRepository<AtencionAplicada, Long> {

    List<AtencionAplicada> findByCitaIdOrderByFechaAplicacionAsc(Long citaId);

    Optional<AtencionAplicada> findTopByMascotaIdAndAtencionIdOrderByFechaAplicacionDesc(Long mascotaId, Long atencionId);
}
