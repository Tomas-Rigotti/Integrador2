package org.example.repository.MySQL;

import org.example.DAO.CarreraDAO;
import org.example.dto.CarreraDTO;
import org.example.entities.Carrera;
import org.example.entities.Estudiante;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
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

    @Override
    public Carrera getCarreraById(int id_carrera) {
        EntityManager em = this.em;
        EntityTransaction et = em.getTransaction();

        try {
            Carrera carrera = em.find(Carrera.class, id_carrera);
            return carrera;
        } catch (RuntimeException e) {
            throw new RuntimeException("Carrera no encontrada", e);
        }
    }
}


