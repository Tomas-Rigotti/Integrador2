package org.example;

import org.example.dto.CarreraInscriptosDTO;
import org.example.dto.EstudianteDTO;
import org.example.entities.Ciudad;
import org.example.entities.Estudiante;
import org.example.service.CarreraService;
import org.example.service.CiudadService;
import org.example.service.EstudianteService;
import org.example.service.InscripcionService;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EstudianteService estudianteService = new EstudianteService();
        CarreraService carreraService = new CarreraService();
        InscripcionService inscripcionService = new InscripcionService();
        CiudadService ciudadService = new CiudadService();

        try {
            //2A) Dar de alta un estudiante

            //2A.1) Creo la ciudad
            Ciudad tandil = new Ciudad(1, "Tandil");
            ciudadService.addCiudad(tandil);

            //2A.2) Creo el estudiante
            Estudiante nuevoEstudiante = new Estudiante(43569781, "Roberto", "Gomez", 21, "Masculino", tandil, 999999);
            estudianteService.addEstudiante(nuevoEstudiante);
            System.out.println("Estudiante dado de alta con exito.");

            //2B) Matricular un estudiante en una carrera
            int dniEstudiante = nuevoEstudiante.getDni();
            int idCarrera = 1;
            inscripcionService.matricularEstudiante(dniEstudiante, idCarrera);
            System.out.println(dniEstudiante + " Matriculado con exito");

            //2C) Recuperar estudiantes por ordenamiento simple
            List<EstudianteDTO> estudiantesPorEdad = estudianteService.getEstudiantesOrderByEdad();
            System.out.println("\n- Estudiantes ordenados por edad: ");
            estudiantesPorEdad.forEach(e->System.out.println(e.toString()));

            //2D) Recuperar estudiante por numero de libreta
            int nroLibreta = 34978;
            EstudianteDTO estudiante = estudianteService.getEstudianteByLibreta(nroLibreta);
            System.out.println("\n- Estudiante con numero de libreta " + nroLibreta + ": -");
            System.out.println(estudiante.toString());


            //2E) Recuperar estudiantes por género
            String generoBuscado = "Femenino";
            List<EstudianteDTO> estudiantesPorGenero = estudianteService.getEstudiantesByGenero(generoBuscado);
            System.out.println("\n- Estudiantes de genero " + generoBuscado + ": -");
            estudiantesPorGenero.forEach(e -> System.out.println(e.toString()));

            //2F) Recuperar carreras ordenadas por inscriptos
            List<CarreraInscriptosDTO> carrerasOrdenadas = carreraService.getCarrerasByInscriptos();
            System.out.println("\n- Carreras por cantidad de inscriptos: -");
            carrerasOrdenadas.forEach(c -> System.out.println(c.getNombreCarrera() + ": " + c.getInscriptos()));

            //2G) Recuperar los estudiantes de una determinada carrera, filtrado por ciudad de residencia.
            int idCarreraFiltro = 1;
            String ciudadFiltro = "Tandil";

            List<EstudianteDTO> estudiantesPorCarreraYCiudad = estudianteService.getEstudiantesPorCarreraYCiudad(idCarreraFiltro, ciudadFiltro);
            System.out.println("\n- Estudiantes de Carrera " + idCarreraFiltro + " que viven en " + ciudadFiltro + ": -");
            estudiantesPorCarreraYCiudad.forEach(e -> System.out.println(e.getNombreCompleto() + " - " + e.getCiudad()));


        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
    }
}