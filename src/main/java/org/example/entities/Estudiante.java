package org.example.entities;

import lombok.*;
import org.example.utils.Genero;
import java.util.*;
import jakarta.persistence.*;

//import javax.persistence.*;


@Getter
@Setter
@ToString
@NoArgsConstructor

//Queries con nombre propio
@NamedQuery(
        name = "Estudiante.GetEstudiantes",
        query = "SELECT e FROM Estudiante e"
)

@NamedQuery(
        name = "Estudiante.GetEstudiantesOrderByEdad",
        query = "SELECT e FROM Estudiante e ORDER BY e.edad ASC"
)

@Entity
@Table(name = "estudiantes")
public class Estudiante {
    @Id
    @Column(name = "dni")
    private int dni;

    @Column(length = 100)
    private String nombre;

    @Column(length = 100)
    private String apellido;

    @Column
    private int edad;

    @Column
    @Enumerated(EnumType.STRING)
    private Genero genero; //Masculino, Femenino, Otro

    @ManyToOne(fetch = FetchType.LAZY)
    private Ciudad ciudad;

    @Column(name = "LU", unique = true)
    private int LU;

    /*@OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Inscripcion> inscripciones = new ArrayList<>();*/


    /*@Column
    private boolean graduado = false;*/


    public Estudiante(int dni, String nombre, String apellido, int edad, Genero genero, Ciudad ciudad, int LU) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.genero = genero;
        this.ciudad = ciudad;
        this.LU = LU;
    }
}
