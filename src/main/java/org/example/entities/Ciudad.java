package org.example.entities;

import lombok.*;
import jakarta.persistence.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table (name = "ciudades")
public class Ciudad {

    //Id de ciudad y forma de generacion
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCiudad;

    //Columna unica en la tabla
    @Column(unique = true)
    private String nombreCiudad;
}
