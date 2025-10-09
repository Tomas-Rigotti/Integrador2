package org.example.entities;

import lombok.*;

import jakarta.persistence.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
//@AllArgsConstructor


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

    public EstudianteCarrera(int id, int id_estudiante, int id_carrera, int inscripcion, int graduacion, int antiguedad){
        this.id = id;
        this.id_estudiante = id_estudiante;
        this.id_carrera = id_carrera;
        this.inscripcion = inscripcion;
        this.graduacion = graduacion;
        this.antiguedad = antiguedad;
    }

}
