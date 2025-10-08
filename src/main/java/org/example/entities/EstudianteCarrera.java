package org.example.entities;

import lombok.*;

import jakarta.persistence.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor


@Entity
public class EstudianteCarrera {
    @Id
    @Column(name = "id")
    private int id;

    @Column(name = "id_estudiante")
    private int id_estudiante;

    @Column(name = "id_carrera")
    private int id_carrera;

    @Column(name = "inscripcion")
    private int inscripcion;

    @Column(name = "graduacion")
    private int graduacion;

    @Column(name = "antiguedad")
    private int antiguedad;
}
