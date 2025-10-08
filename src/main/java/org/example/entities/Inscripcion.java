package org.example.entities;

import lombok.*;
import jakarta.persistence.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor


@Entity
@Table (name = "inscripciones")
public class Inscripcion {

    public Inscripcion(Estudiante estudiante, Carrera carrera) {
        this.estudiante = estudiante;
        this.carrera = carrera;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idInscripcion;

    @ManyToOne
    @JoinColumn(name = "dni")
    private Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name = "id_carrera", nullable = false)
    private Carrera carrera;

    @Column
    private int antiguedad;

    @Column
    private LocalDate fechaInscripcion;

    @Column
    private LocalDate fechaGraduacion;

    @Column
    private boolean graduado;

    public Inscripcion(Estudiante estudiante, Carrera carrera, LocalDate fechaInscripcion, LocalDate fechaGraduacion, boolean graduado) {
        this.estudiante = estudiante;
        this.carrera = carrera;
        this.antiguedad = 0;
        this.fechaInscripcion = fechaInscripcion;
        this.fechaGraduacion = fechaGraduacion;
        this.graduado = false;
    }
}
