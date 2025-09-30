package org.example.dto;

import lombok.*;
import org.example.entities.Ciudad;
import org.example.utils.Genero;

@Getter
@Setter
@ToString
@NoArgsConstructor

public class EstudianteDTO {
    private String nombre;
    private String apellido;
    private int edad;
    private Genero genero;
    private Ciudad ciudad;
}
