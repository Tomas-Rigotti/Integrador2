package org.example.DAO;

import org.example.dto.CarreraInscriptosDTO;
import org.example.entities.Carrera;

import java.util.List;

public interface CarreraDAO {
    //recuperar las carreras con estudiantes inscriptos, y ordenar por cantidad de inscriptos.
    List<CarreraInscriptosDTO> getCarrerasByInscriptos();

    //Find carreraById
    Carrera getCarreraById(int id_carrera);

    //Agregar Carrera
    void addCarrera(Carrera carrera);

    List<Object[]> getReporteInscritosEgresados();
}
