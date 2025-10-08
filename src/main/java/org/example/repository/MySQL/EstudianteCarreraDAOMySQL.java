package org.example.repository.MySQL;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.example.DAO.EstudianteCarreraDAO;
import org.example.entities.EstudianteCarrera;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

//@AllArgsConstructor
@NoArgsConstructor

public class EstudianteCarreraDAOMySQL implements EstudianteCarreraDAO {

    private static volatile EstudianteCarreraDAOMySQL instance;
    private EntityManager em;

    private EstudianteCarreraDAOMySQL(EntityManager em) {
        this.em = em;
    }

    public static EstudianteCarreraDAOMySQL getInstance(EntityManager em) {
        return instance == null ? instance = new EstudianteCarreraDAOMySQL(em) : instance;
    }

    @Override
    public void addEstudianteCarrera(EstudianteCarrera inscripcion) {
        EntityTransaction et = this.em.getTransaction();
        try {
            et.begin();
            this.em.persist(inscripcion);
            et.commit();
        } catch (Exception e) {
            if (et != null && et.isActive()) {
                et.rollback();
            }
            throw new RuntimeException("Error al registrar la inscripción (EstudianteCarrera)", e);
        }
    }
}
