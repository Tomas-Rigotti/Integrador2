package org.example.DAO;

import org.example.dto.CarreraDTO;

import java.util.List;

public interface CarreraDAO {
    //recuperar las carreras con estudiantes inscriptos, y ordenar por cantidad de inscriptos.
    List<CarreraDTO> getCarrerasByInscriptos();
}
