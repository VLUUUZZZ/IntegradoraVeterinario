package mx.edu.utez.veterinaria.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "veterinarios")
@Getter
@Setter
@NoArgsConstructor
public class Veterinario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nombreCompleto;

    @Column(nullable = false, length = 80)
    private String especialidad;

    @Column(length = 10)
    private String telefono;

    @Column(length = 120)
    private String correo;

    @Column(nullable = false)
    private boolean activo = true;
}
