package mx.edu.utez.veterinaria.repository;

import mx.edu.utez.veterinaria.model.Cita;
import mx.edu.utez.veterinaria.model.EstadoCita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Long> {

    @Query("""
            select count(c) > 0 from Cita c
            where c.veterinario.id = :veterinarioId
              and c.estado not in :estadosLibres
              and c.inicio < :fin
              and c.fin > :inicio
              and (:citaId is null or c.id <> :citaId)
            """)
    boolean existeTraslape(@Param("veterinarioId") Long veterinarioId,
                           @Param("inicio") LocalDateTime inicio,
                           @Param("fin") LocalDateTime fin,
                           @Param("estadosLibres") Collection<EstadoCita> estadosLibres,
                           @Param("citaId") Long citaId);

    List<Cita> findByInicioBetweenOrderByInicioAsc(LocalDateTime desde, LocalDateTime hasta);

    List<Cita> findAllByOrderByInicioDesc();

    List<Cita> findByMascotaIdOrderByInicioDesc(Long mascotaId);
}
