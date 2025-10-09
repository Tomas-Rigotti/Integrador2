package org.example;

import org.example.dto.CarreraInscriptosDTO;
import org.example.dto.CarreraReporteAnualDTO;
import org.example.dto.EstudianteDTO;
import org.example.dto.ReporteDTO;
import org.example.entities.Ciudad;
import org.example.entities.Estudiante;
import org.example.factory.JPAUtil;
import org.example.helper.CSVReader;
import org.example.service.*;

import javax.persistence.EntityManager;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EstudianteService estudianteService = new EstudianteService();
        CarreraService carreraService = new CarreraService();
        InscripcionService inscripcionService = new InscripcionService();
        CiudadService ciudadService = new CiudadService();
        EstudianteCarreraService estudianteCarreraService = new EstudianteCarreraService();
        EntityManager em = JPAUtil.getEntityManager();

        //Inicio el CSVReader
        CSVReader lectorCSV = new CSVReader(em,ciudadService,estudianteCarreraService,estudianteService,carreraService);

        //Intento la carga de datos
        try {
            lectorCSV.populateDB();
            System.out.println("Carga de datos desde CSV completada.");
        } catch (Exception e) {
            System.err.println("¡Error CRÍTICO durante la carga de la base de datos!");
            e.printStackTrace();
        }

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


            //3)Generar un reporte de las carreras, que para cada carrera incluya información de los
            //inscriptos y egresados por año. Se deben ordenar las carreras alfabéticamente, y presentar
            //los años de manera cronológica.

            List<ReporteDTO> reporteAcademico = carreraService.generarReporteAcademico();

            System.out.println("\n- Reporte de inscriptos y egresados por anio: ");

            for (ReporteDTO carreraDTO : reporteAcademico) {
                System.out.println("\nCARRERA: " + carreraDTO.getNombreCarrera());
                for (CarreraReporteAnualDTO anualDTO : carreraDTO.getReporteAnual()) {
                    System.out.printf("  - Año %d: Inscriptos: %d, Egresados: %d%n",
                            anualDTO.getAnio(),
                            anualDTO.getTotalInscriptos(),
                            anualDTO.getTotalEgresados());
                }
            }

        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
    }
}