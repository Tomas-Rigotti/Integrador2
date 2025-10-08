package org.example.dto;


import lombok.*;
import org.example.entities.Ciudad;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@NoArgsConstructor

public class InscripcionDTO {
    private int idInscripcion;
    private LocalDate fechaInscripcion;
    private int antiguedad;
    private LocalDate fechaGraduacion;
    private boolean isGraduado;
    private int dniEstudiante;
    private String nombreCompletoEstudiante;
    private int idCarrera;
    private String nombreCarrera;
}
