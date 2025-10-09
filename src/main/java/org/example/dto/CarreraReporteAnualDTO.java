package org.example.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class CarreraReporteAnualDTO {
    private int anio;
    private Long totalInscriptos;
    private Long totalEgresados;

    public CarreraReporteAnualDTO(int anio, Long totalInscriptos, Long totalEgresados) {
        this.anio = anio;
        this.totalInscriptos = totalInscriptos;
        this.totalEgresados = totalEgresados;
    }
}
