package mx.edu.utez.veterinaria.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "atenciones")
@Getter
@Setter
@NoArgsConstructor
public class Atencion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 120)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoAtencion tipo;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioBase;

    @Column(nullable = false)
    private Integer duracionMinutos;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "atencion_especie",
            joinColumns = @JoinColumn(name = "atencion_id"),
            inverseJoinColumns = @JoinColumn(name = "especie_id"))
    private Set<Especie> especies = new HashSet<>();

    private Integer edadMinimaDias;

    private Integer intervaloDias;

    @ManyToOne
    @JoinColumn(name = "insumo_requerido_id")
    private Insumo insumoRequerido;

    @Column(precision = 10, scale = 2)
    private BigDecimal cantidadInsumo;

    @Column(nullable = false)
    private boolean activa = true;
}
