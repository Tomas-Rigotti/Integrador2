package org.example.DAO;

import org.example.dto.ReporteDTO;
import org.example.entities.Estudiante;
import org.example.entities.Inscripcion;

import java.util.List;

public interface InscripcionDAO {

    //Usado para matricular estudiante
    void guardar(Inscripcion inscripcion);

    List<Estudiante> getEstudiantesPorCarreraYCiudad(int idCarrera, String nombreCiudad);

    //Devolver reporte de las carreras
    ReporteDTO getReporte();

    //void matricularEstudiante(Inscripcion inscripcion);
}
