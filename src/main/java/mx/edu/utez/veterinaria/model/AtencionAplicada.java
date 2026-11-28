package mx.edu.utez.veterinaria.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "atenciones_aplicadas")
@Getter
@Setter
@NoArgsConstructor
public class AtencionAplicada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cita_id")
    private Cita cita;

    @ManyToOne(optional = false)
    @JoinColumn(name = "mascota_id")
    private Mascota mascota;

    @ManyToOne(optional = false)
    @JoinColumn(name = "atencion_id")
    private Atencion atencion;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false)
    private LocalDateTime fechaAplicacion;
}
