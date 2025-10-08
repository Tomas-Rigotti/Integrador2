package org.example.dto;

import lombok.*;
import org.example.entities.Ciudad;

@Getter
@Setter
@ToString
@NoArgsConstructor

public class EstudianteDTO {
    private String nombre;
    private String apellido;
    private int edad;
    private String genero;
    private Ciudad ciudad;
}
