package org.example.service;

import org.example.DAO.CarreraDAO;
import org.example.dto.CarreraInscriptosDTO;
import org.example.dto.CarreraReporteAnualDTO;
import org.example.dto.ReporteDTO;
import org.example.entities.Carrera;
import org.example.repository.AbstractDAOFactory;

import java.util.*;

public class CarreraService {

    private CarreraDAO carreraDAO;

    public CarreraService() {
        AbstractDAOFactory factory = AbstractDAOFactory.getDAOFactory(AbstractDAOFactory.MYSQL_JPA_FACTORY);
        assert factory != null;
        this.carreraDAO = factory.getCarreraDAO();
    }

    public List<CarreraInscriptosDTO> getCarrerasByInscriptos() {
        try {
            return carreraDAO.getCarrerasByInscriptos();
        } catch (RuntimeException e) {
            throw new RuntimeException("Error de servicio al listar carreras por inscriptos.", e);
        }
    }

    public void addCarrera(Carrera carrera) {
        if (carrera.getNombreCarrera() == null || carrera.getNombreCarrera().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la carrera no puede estar vacío.");
        }

        try {
            this.carreraDAO.addCarrera(carrera);
        } catch (RuntimeException e) {
            throw new RuntimeException("Error de servicio al guardar la carrera.", e);
        }
    }

    public Carrera getCarreraById(int idCarrera) {
        if (idCarrera <= 0) {
            throw new IllegalArgumentException("El ID de la carrera debe ser un número positivo.");
        }

        Carrera carrera = this.carreraDAO.getCarreraById(idCarrera);

        if (carrera == null) {
            throw new IllegalArgumentException("Carrera con ID " + idCarrera + " no encontrada en la base de datos.");
        }

        return carrera;
    }

    public List<ReporteDTO> generarReporteAcademico() {
            List<Object[]> resultadosBrutos = this.carreraDAO.getReporteInscritosEgresados();

            Map<String, List<CarreraReporteAnualDTO>> reportePorCarrera = new HashMap<>();

            for (Object[] fila : resultadosBrutos) {
                String nombreCarrera = (String) fila[0];

                Integer anio = (Integer) fila[1];
                Long inscriptos = (Long) fila[2];
                Long egresados = (Long) fila[3];

                CarreraReporteAnualDTO reporteAnual = new CarreraReporteAnualDTO(anio, inscriptos, egresados);
                reportePorCarrera
                        .computeIfAbsent(nombreCarrera, k -> new ArrayList<>())
                        .add(reporteAnual);
            }
            List<ReporteDTO> reporteFinal = new ArrayList<>();

            for (Map.Entry<String, List<CarreraReporteAnualDTO>> entry : reportePorCarrera.entrySet()) {
                String nombreCarrera = entry.getKey();
                List<CarreraReporteAnualDTO> datosAnuales = entry.getValue();
                reporteFinal.add(new ReporteDTO(nombreCarrera, datosAnuales));
            }
            Collections.sort(reporteFinal);

            return reporteFinal;
        }
    }



