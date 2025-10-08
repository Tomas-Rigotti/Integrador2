package org.example.dto;

import lombok.*;
import org.example.entities.Ciudad;

@Getter
@Setter
@ToString
@NoArgsConstructor

public class EstudianteDTO {
    private int dni;
    private String nombreCompleto;
    private int edad;
    private String genero;
    private String ciudad;
}
