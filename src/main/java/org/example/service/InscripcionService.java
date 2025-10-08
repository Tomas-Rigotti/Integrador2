package org.example.service;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.example.DAO.CarreraDAO;
import org.example.DAO.EstudianteDAO;
import org.example.DAO.InscripcionDAO;
import org.example.dto.InscripcionDTO;
import org.example.entities.Carrera;
import org.example.entities.Estudiante;
import org.example.entities.Inscripcion;
import org.example.repository.AbstractDAOFactory;
import org.example.repository.MySQL.CarreraDAOMySQL;
import org.example.repository.MySQL.EstudianteDAOMySQL;
import org.example.repository.MySQL.InscripcionDAOMySQL;
import java.time.LocalDate;

public class InscripcionService {

    private EstudianteDAO estudianteDAO;
    private CarreraDAO carreraDAO;
    private InscripcionDAO inscripcionDAO;

    public InscripcionService(){
        AbstractDAOFactory factory = AbstractDAOFactory.getDAOFactory(AbstractDAOFactory.MYSQL_JPA_FACTORY);
        this.estudianteDAO = factory.getEstudianteDAO();
        this.carreraDAO = factory.getCarreraDAO();
        this.inscripcionDAO = factory.getInscripcionDAO();
    }

    public InscripcionDTO matricularEstudiante(int dni, int id_carrera) {
        Estudiante estudiante = this.estudianteDAO.getEstudianteByDni(dni);
        Carrera carrera = this.carreraDAO.getCarreraById(id_carrera);

        if (estudiante == null || carrera == null) {
            throw new IllegalArgumentException("Estudiante o Carrera no encontrados.");
        }

        Inscripcion nuevaInscripcion = new Inscripcion(estudiante, carrera);

        nuevaInscripcion.setFechaInscripcion(LocalDate.now());
        nuevaInscripcion.setAntiguedad(0);

        this.inscripcionDAO.guardar(nuevaInscripcion);

        return mapToDTO(nuevaInscripcion);
    }


    private InscripcionDTO mapToDTO(Inscripcion inscripcion) {
        InscripcionDTO dto = new InscripcionDTO();

        //Datos de inscripcion
        dto.setIdInscripcion(inscripcion.getIdInscripcion());
        dto.setFechaInscripcion(inscripcion.getFechaInscripcion());
        dto.setAntiguedad(inscripcion.getAntiguedad());
        dto.setGraduado(inscripcion.isGraduado());

        //Datos de estudiante
        dto.setDniEstudiante(inscripcion.getEstudiante().getDni());
        dto.setNombreCompletoEstudiante(
                inscripcion.getEstudiante().getNombre() + " " + inscripcion.getEstudiante().getApellido()
        );

        //Datos de carrera
        dto.setIdCarrera(inscripcion.getCarrera().getIdCarrera());
        dto.setNombreCarrera(inscripcion.getCarrera().getNombreCarrera());

        return dto;
    }
}
