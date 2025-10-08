package org.example.service;

import org.example.DAO.EstudianteCarreraDAO;
import org.example.entities.EstudianteCarrera;
import org.example.repository.AbstractDAOFactory;

public class EstudianteCarreraService {

    private final EstudianteCarreraDAO estudianteCarreraDAO;

    public EstudianteCarreraService() {
        AbstractDAOFactory factory = AbstractDAOFactory.getDAOFactory(AbstractDAOFactory.MYSQL_JPA_FACTORY);
        assert factory != null;
        this.estudianteCarreraDAO = (EstudianteCarreraDAO) factory.getEstudianteCarreraDAO();
    }

    public void addEstudianteCarrera(EstudianteCarrera inscripcion) {

        try {
            this.estudianteCarreraDAO.addEstudianteCarrera(inscripcion);
        } catch (RuntimeException e) {
            throw new RuntimeException("Error de servicio al registrar la inscripción.", e);
        }
    }

}