package mx.edu.utez.veterinaria.repository;

import mx.edu.utez.veterinaria.model.Lote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface LoteRepository extends JpaRepository<Lote, Long> {

    List<Lote> findByInsumoIdOrderByFechaCaducidadAsc(Long insumoId);

    List<Lote> findByInsumoIdAndCantidadDisponibleGreaterThanEqualAndFechaCaducidadGreaterThanEqualOrderByFechaCaducidadAsc(
            Long insumoId, BigDecimal cantidad, LocalDate hoy);

    boolean existsByInsumoIdAndCodigoIgnoreCase(Long insumoId, String codigo);
}
