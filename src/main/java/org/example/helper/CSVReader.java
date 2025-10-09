package org.example.helper;

import org.example.DAO.CiudadDAO;
import org.example.DAO.EstudianteCarreraDAO;
import org.example.entities.*;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.example.service.*;

import org.example.repository.*;
import org.example.repository.MySQL.*;

import javax.persistence.EntityManager;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Date;

public class CSVReader {
    private EntityManager em;
    private final CiudadService ciudadService;
    private final EstudianteCarreraService ecService;
    private final EstudianteService estudianteService;
    private final CarreraService carreraService;

    public CSVReader(EntityManager em, CiudadService ciudadService,
                     EstudianteCarreraService ecService, EstudianteService estudianteService,CarreraService carreraService) {
        this.em = em;
        this.ciudadService = ciudadService;
        this.ecService = ecService;
        this.estudianteService = estudianteService;
        this.carreraService = carreraService;
    }

    private Iterable<CSVRecord> getData(String archivo) throws IOException {
        String path = "integrador2\\src\\main\\resources\\" + archivo;
        // String path = "integrador2/src/main/resources/" + archivo; //para linux
        Reader in = new FileReader(path);
        String[] header = {};
        CSVParser csvParser = CSVFormat.EXCEL.withHeader(header).parse(in);

        Iterable<CSVRecord> records = csvParser.getRecords();
        return records;
    }

    public void populateDB() throws Exception {
        try {
            em.getTransaction().begin();
            insertEstudiantes();
            insertCarreras();
            insertMatriculas();
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void insertEstudiantes() throws IOException {
        for(CSVRecord row : getData("estudiantes.csv")) {
            //DNI,nombre,apellido,edad,genero,ciudad,LU
            if(row.size() >= 7) {
                String dniString = row.get(0);
                String nombre = row.get(1);
                String apellido = row.get(2);
                String edadString = row.get(3);
                String genero = row.get(4);
                String nombreCiudadCSV = row.get(5);

                Ciudad ciudadEntity = ciudadService.getCiudadByNombre(nombreCiudadCSV);
                if(ciudadEntity == null) {
                    System.out.println("No existe la ciudad");
                }

                String nroLUString = row.get(6);
                if(!dniString.isEmpty() && !nombre.isEmpty() && !apellido.isEmpty() && !edadString.isEmpty() && !genero.isEmpty() && !nroLUString.isEmpty() && !(ciudadEntity == null))
                {
                    try {
                        int LU = Integer.parseInt(nroLUString);
                        int edad = Integer.parseInt(edadString);
                        int dni = Integer.parseInt(dniString);
                        Estudiante estudiante = new Estudiante(dni, nombre, apellido, edad, genero, ciudadEntity, LU);
                        estudianteService.addEstudiante(estudiante);
                    } catch (NumberFormatException e) {
                        System.err.println("Error de formato en datos de dirección: " + e.getMessage());
                    }
                }
            }
        }
    }
    private void insertCarreras() throws IOException {
        for(CSVRecord row : getData("carreras.csv")) {
            //id_carrera,nombre, duracion
            if(row.size() >= 3) {
                String id_carreraString = row.get(0);
                String nombre = row.get(1);
                String duracionString = row.get(2);
                if(!id_carreraString.isEmpty() && !nombre.isEmpty() && !duracionString.isEmpty()) {
                    try {
                        int id_carrera = Integer.parseInt(id_carreraString);
                        int duracion = Integer.parseInt(duracionString);
                        Carrera carrera = new Carrera(id_carrera, nombre, duracion);
                        carreraService.addCarrera(carrera);
                    } catch (NumberFormatException e) {
                        System.err.println("Error de formato en datos de dirección: " + e.getMessage());
                    }
                }
            }
        }
    }
    private void insertMatriculas() throws IOException {

        // Define el formato del CSV (con separador punto y coma y cabecera)
        CSVFormat csvFormat = CSVFormat.Builder.create()
                .setDelimiter(';')
                .setHeader() // Asume que la primera fila es el encabezado
                .setSkipHeaderRecord(true)
                .build();

        int filasProcesadas = 0;
        int filasIgnoradas = 0;

        try (Reader reader = new FileReader("estudianteCarrera.csv");
             CSVParser csvParser = new CSVParser(reader, csvFormat)) {

            System.out.println("\n--- Iniciando carga de inscripciones (EstudianteCarrera) ---");

            for (CSVRecord row : csvParser) {
                try {

                    int id = Integer.parseInt(row.get("id"));
                    int dni = Integer.parseInt(row.get("id_estudiante"));
                    int idCarrera = Integer.parseInt(row.get("id_carrera"));
                    int anioInscripcion = Integer.parseInt(row.get("inscripcion"));

                    String anioFinStr = row.get("graduacion");
                    int anioGraduacion = anioFinStr.isEmpty() ? 0 : Integer.parseInt(anioFinStr);

                    int antiguedad = Integer.parseInt(row.get("antiguedad"));

                    estudianteService.getEstudianteByDni(dni);
                    carreraService.getCarreraById(idCarrera);

                    EstudianteCarrera estudianteCarrera = new EstudianteCarrera(
                            id,
                            dni,
                            idCarrera,
                            anioInscripcion,
                            anioGraduacion,
                            antiguedad
                    );

                    ecService.addEstudianteCarrera(estudianteCarrera);
                    filasProcesadas++;

                } catch (NumberFormatException e) {
                    System.err.println("Fila " + row.getRecordNumber() + " ignorada: Error de formato en un campo numérico. " + e.getMessage());
                    filasIgnoradas++;
                } catch (IllegalArgumentException e) {
                    System.err.println("Fila " + row.getRecordNumber() + " ignorada: Error de entidad no encontrada. " + e.getMessage());
                    filasIgnoradas++;
                } catch (RuntimeException e) {
                    System.err.println("Fila " + row.getRecordNumber() + " ignorada: Error de persistencia. " + e.getMessage());
                    filasIgnoradas++;
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo CSV: " + e.getMessage());
        }
    }
        /*for(CSVRecord row : getData("estudianteCarrera.csv")) {
            //id,id_estudiante,id_carrera,inscripcion,graduacion,antiguedad
            if(row.size() >= 6) {
                String idString = row.get(0);
                String dniString = row.get(1);
                String id_carreraString = row.get(2);
                String anio_inicioString = row.get(3);
                String anio_finString = row.get(4);
                String antiguedadString = row.get(5);
                if(!dniString.isEmpty() && !id_carreraString.isEmpty() && !anio_inicioString.isEmpty() && !anio_finString.isEmpty()) {
                    try {

                        int id =  Integer.parseInt(idString);
                        int id_estudiante = Integer.parseInt(dniString);
                        int id_carrera = Integer.parseInt(id_carreraString);
                        int inscripcion = Integer.parseInt(anio_inicioString);
                        int graduacion = Integer.parseInt(anio_finString);
                        int antiguedad = Integer.parseInt(antiguedadString);

                        Estudiante estudiante = er.getEstudianteByDni(id_estudiante);
                        Carrera carrera = cr.getCarreraById(id_carrera);
                        EstudianteCarrera estudianteCarrera = new EstudianteCarrera(id, id_estudiante, id_carrera, inscripcion, graduacion, antiguedad);
                        ecService.addEstudianteCarrera(estudianteCarrera);

                    } catch (NumberFormatException e) {
                        System.err.println("Error de formato en datos de dirección: " + e.getMessage());
                    }
                }
            }
        }*/
    }
