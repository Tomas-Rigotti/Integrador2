package org.example.DAO;

import org.example.dto.CarreraDTO;
import org.example.entities.Carrera;

import java.util.List;

public interface CarreraDAO {
    //recuperar las carreras con estudiantes inscriptos, y ordenar por cantidad de inscriptos.
    List<CarreraDTO> getCarrerasByInscriptos();

    //Find carreraById
    Carrera getCarreraById(int id_carrera);
}
