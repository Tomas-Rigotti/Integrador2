package org.example.repository.MySQL;

import java.util.*;

import org.example.DAO.EstudianteDAO;
import org.example.dto.EstudianteDTO;
import org.example.entities.Ciudad;
import org.example.entities.Estudiante;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;


public class EstudianteDAOMySQL implements EstudianteDAO {

    private static volatile EstudianteDAOMySQL instance;
    private javax.persistence.EntityManager em;

    private EstudianteDAOMySQL(javax.persistence.EntityManager em) {
        this.em = em;
    }

    public static EstudianteDAOMySQL getInstance(EntityManager em) {
        return instance == null ? instance = new EstudianteDAOMySQL(em) : instance;
    }


    public Estudiante getEstudianteByDni(int dni){
        EntityManager em = this.em;
        EntityTransaction et = em.getTransaction();

        try {
            Estudiante estudiante = em.find(Estudiante.class, dni);
            return estudiante;
        } catch (RuntimeException e) {
            throw new RuntimeException("Estudiante no encontrado", e);
        }
    }

    @Override
    public void addEstudiante(Estudiante estudiante) {
        EntityManager em = this.em;
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.persist(estudiante);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) {
                et.rollback();
            }
            throw new RuntimeException("Error al dar de alta al estudiante", e);
        }
    }

    @Override
    public List<EstudianteDTO> GetEstudiantesOrderByEdad() {
        /*Aca estoy usando la named query, pero hay que ver que la query retorne EstudianteDTO y no Estudiante
        return em.createNamedQuery("Estudiante.GetEstudiantesOrderByEdad", Estudiante.class)
                .getResultList();*/
        return null;
    }

    @Override
    public EstudianteDTO getEstudianteByLibreta(int numLibreta) {
        return null;
        //Devolver EstudianteDTO
    }

    @Override
    public List<EstudianteDTO> getEstudiantesByGenero(String genero) {
        return null;
        //Devolver lista de EstudianteDTO
    }

    @Override
    public List<EstudianteDTO> getEstudiantesByCiudad(Ciudad ciudad) {
        return null;
        //Devolver lista de EstudianteDTO
    }
}
