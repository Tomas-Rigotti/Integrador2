package org.example.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.util.List;

@Getter
@Setter
@ToString

public class ReporteDTO implements Comparable<ReporteDTO>{
    private String nombreCarrera;
    private List<CarreraReporteAnualDTO> reporteAnual;

    public ReporteDTO(String nombreCarrera, List<CarreraReporteAnualDTO> reporteAnual) {
        this.nombreCarrera = nombreCarrera;
        this.reporteAnual = reporteAnual;
    }

    @Override
    public int compareTo(ReporteDTO o) {
        return this.nombreCarrera.compareTo(o.nombreCarrera);
    }
}
