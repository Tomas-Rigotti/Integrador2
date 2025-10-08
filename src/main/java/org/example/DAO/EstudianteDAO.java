package org.example.DAO;

import org.example.dto.EstudianteDTO;
import org.example.entities.Ciudad;
import org.example.entities.Estudiante;

import java.util.*;

public interface EstudianteDAO {

    //Get byDni
    Estudiante getEstudianteByDni(int dni);

    //Dar de alta un estudiante
    void addEstudiante(Estudiante estudiante);

    //Recuperar todos los estudiantes segun ordenamiento simple
    List<EstudianteDTO> GetEstudiantesOrderByEdad();

    //Recuperar estudiantes por numero de libreta
    EstudianteDTO getEstudianteByLibreta(int numLibreta);

    //Recuperar estudiantes por genero, ver si esta bien mandar el genero
    List<EstudianteDTO> getEstudiantesByGenero(String genero);

    //Recuperar estudiantes por ciudad, ver si esta bien mandar la ciudad asi
    List<EstudianteDTO> getEstudiantesByCiudad(Ciudad ciudad);
}
