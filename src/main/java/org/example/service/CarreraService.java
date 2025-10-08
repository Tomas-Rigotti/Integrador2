package org.example.service;

import org.example.DAO.CarreraDAO;
import org.example.dto.CarreraInscriptosDTO;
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
}
