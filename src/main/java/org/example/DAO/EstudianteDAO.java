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
    List<Estudiante> getEstudiantesOrderByEdad();

    //Recuperar estudiantes por numero de libreta
    Estudiante getEstudianteByLibreta(int numLibreta);

    //Recuperar estudiantes por genero
    List<Estudiante> getEstudiantesByGenero(String genero);

    /*Recuperar estudiantes por ciudad
    List<EstudianteDTO> getEstudiantesByCiudad(Ciudad ciudad);*/
}
