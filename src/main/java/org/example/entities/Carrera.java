package org.example.entities;

import lombok.*;
import jakarta.persistence.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "carreras")
public class Carrera {
    @Id
    @Column(name = "id_carrera")
    private int idCarrera;

    @Column(name = "carrera", nullable = false)
    private String nombreCarrera;

    @Column(name = "duracion")
    private int duracionCarrera;
}
