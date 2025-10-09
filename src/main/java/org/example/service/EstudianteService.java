package org.example.service;

import org.example.DAO.EstudianteDAO;
import org.example.DAO.InscripcionDAO;
import org.example.dto.EstudianteDTO;
import org.example.entities.Estudiante;
import org.example.repository.AbstractDAOFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class EstudianteService {

    private EstudianteDAO estudianteDAO;
    private InscripcionDAO inscripcionDAO;

    public EstudianteService(){
        AbstractDAOFactory factory = AbstractDAOFactory.getDAOFactory(AbstractDAOFactory.MYSQL_JPA_FACTORY);
        assert factory != null;
        this.estudianteDAO = factory.getEstudianteDAO();
        this.inscripcionDAO = factory.getInscripcionDAO();
    }

    public void addEstudiante(Estudiante estudiante) {

        Estudiante estudianteExistente = this.estudianteDAO.getEstudianteByDni(estudiante.getDni());

        if (estudianteExistente != null) {
            throw new IllegalArgumentException("Ya existe un estudiante registrado con el DNI: " + estudiante.getDni());
        }

        try {
            this.estudianteDAO.addEstudiante(estudiante);
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al registrar el estudiante en la base de datos.", e);
        }
    }

    public List<EstudianteDTO> getEstudiantesOrderByEdad() {
        List<Estudiante> estudiantes = this.estudianteDAO.getEstudiantesOrderByEdad();
        List<EstudianteDTO> dtos = new ArrayList<>();

        for (Estudiante estudiante : estudiantes) {
            EstudianteDTO dto = mapToDTO(estudiante);
            dtos.add(dto);
        }

        return dtos;
    }

    public List<EstudianteDTO> getEstudiantesPorCarreraYCiudad(int idCarrera, String nombreCiudad) {

        List<Estudiante> entidades = this.inscripcionDAO.getEstudiantesPorCarreraYCiudad(idCarrera, nombreCiudad);

        if (entidades.isEmpty()) {
            return Collections.emptyList();
        }

        return entidades.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public EstudianteDTO getEstudianteByLibreta(int numLibreta){
        Estudiante estudiante = this.estudianteDAO.getEstudianteByLibreta(numLibreta);
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante con número de libreta " + numLibreta + " no fue encontrado.");
        }
        return mapToDTO(estudiante);
    }

    public List<EstudianteDTO> getEstudiantesByGenero(String genero){
        List<Estudiante> estudiantes = this.estudianteDAO.getEstudiantesByGenero(genero);
        List<EstudianteDTO> dtos = new ArrayList<>();

        for (Estudiante estudiante : estudiantes) {
            EstudianteDTO dto = mapToDTO(estudiante);
            dtos.add(dto);
        }

        return dtos;
    }

    public Estudiante getEstudianteByDni(int dni) {
        if (dni <= 0) {
            throw new IllegalArgumentException("El DNI debe ser un número positivo.");
        }

        Estudiante estudiante = this.estudianteDAO.getEstudianteByDni(dni);

        if (estudiante == null) {
            // Lanza una excepción clara para que el código de carga del CSV pueda ignorar la fila.
            throw new IllegalArgumentException("Estudiante con DNI " + dni + " no encontrado en la base de datos.");
        }

        return estudiante;
    }

    private EstudianteDTO mapToDTO(Estudiante estudiante) {
        EstudianteDTO dto = new EstudianteDTO();

        dto.setDni(estudiante.getDni());
        dto.setNombreCompleto(estudiante.getNombre() + " " + estudiante.getApellido());
        dto.setEdad(estudiante.getEdad());
        dto.setGenero(estudiante.getGenero());
        dto.setCiudad(estudiante.getCiudad().getNombreCiudad());

        return dto;
    }
}
