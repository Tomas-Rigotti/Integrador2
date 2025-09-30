package org.example.repository.MySQL;

import org.example.DAO.CarreraDAO;
import org.example.dto.CarreraDTO;
import javax.persistence.EntityManager;
import java.util.List;

public class CarreraDAOMySQL implements CarreraDAO {
    private static volatile CarreraDAOMySQL instance;
    private javax.persistence.EntityManager em;

    private CarreraDAOMySQL(javax.persistence.EntityManager em) {
        this.em = em;
    }

    public static CarreraDAOMySQL getInstance(EntityManager em) {
        return instance == null ? instance = new CarreraDAOMySQL(em) : instance;
    }
    @Override
    public List<CarreraDTO> getCarrerasByInscriptos() {
        //Devolver lista de CarreraDTO
        return null;
    }
}
