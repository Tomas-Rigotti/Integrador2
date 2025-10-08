package org.example.service;

import org.example.DAO.CarreraDAO;
import org.example.dto.CarreraInscriptosDTO;
import org.example.entities.Carrera;
import org.example.repository.AbstractDAOFactory;
import java.util.List;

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
}
