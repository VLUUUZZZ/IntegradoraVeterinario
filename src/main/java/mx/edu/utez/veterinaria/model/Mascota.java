package mx.edu.utez.veterinaria.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "mascotas")
@Getter
@Setter
@NoArgsConstructor
public class Mascota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String nombre;

    @ManyToOne(optional = false)
    @JoinColumn(name = "especie_id")
    private Especie especie;

    @Column(length = 80)
    private String raza;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Sexo sexo;

    @Column(nullable = false)
    private LocalDate fechaNacimiento;

    @Column(nullable = false)
    private boolean fechaEstimada;

    @Column(length = 300)
    private String senas;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoMascota estado = EstadoMascota.ACTIVA;

    @ManyToOne(optional = false)
    @JoinColumn(name = "dueno_id")
    private Dueno dueno;
}
