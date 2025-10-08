package org.example.DAO;

import org.example.dto.CarreraDTO;
import org.example.dto.ReporteDTO;
import org.example.entities.Carrera;
import org.example.entities.Estudiante;
import org.example.entities.Inscripcion;

import java.util.List;

public interface InscripcionDAO {

    void guardar(Inscripcion inscripcion);

    //Creo que va en carrera, porque devuelve una lista de carreras
    //List<CarreraDTO> getCarrerasConInscriptos();

    //Devolver reporte de las carreras
    ReporteDTO getReporte();

    void matricularEstudiante(Inscripcion inscripcion);
}
