package org.example.entities;

import lombok.*;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor

@Entity
@Table(name = "carreras")
public class Carrera {
    @Id
    @Column(name = "id_carrera")
    // No va porque ya me dan IDs @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCarrera;

    @Column(name = "carrera", nullable = false)
    private String nombreCarrera;

    @Column(name = "duracion")
    private int duracionCarrera;

    /* No se si va
    @OneToMany(mappedBy = "carrera", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Inscripcion> inscripciones = new ArrayList<>();*/

    public Carrera(int idCarrera, String nombreCarrera, int duracionCarrera) {
        this.idCarrera = idCarrera;
        this.nombreCarrera = nombreCarrera;
        this.duracionCarrera = duracionCarrera;
    }
}
