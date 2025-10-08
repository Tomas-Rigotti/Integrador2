package org.example.repository.MySQL;

import java.util.*;

import org.example.DAO.EstudianteDAO;
import org.example.entities.Estudiante;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;


public class EstudianteDAOMySQL implements EstudianteDAO {

    private static volatile EstudianteDAOMySQL instance;
    private EntityManager em;

    private EstudianteDAOMySQL(EntityManager em) {
        this.em = em;
    }

    public static EstudianteDAOMySQL getInstance(EntityManager em) {
        return instance == null ? instance = new EstudianteDAOMySQL(em) : instance;
    }


    public Estudiante getEstudianteByDni(int dni){
        EntityManager em = this.em;

        Estudiante estudiante = em.find(Estudiante.class, dni);
        return estudiante;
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
    public List<Estudiante> getEstudiantesOrderByEdad() {
        String jpql = "SELECT e FROM Estudiante e ORDER BY e.edad ASC";

        try {
            List<Estudiante> estudiantes = this.em.createQuery(jpql, Estudiante.class)
                    .getResultList();
            return estudiantes;

        } catch (Exception e) {
            throw new RuntimeException("Error al obtener la lista de estudiantes por edad.", e);
        }
    }

    @Override
    public Estudiante getEstudianteByLibreta(int numLibreta) {
        EntityManager em = this.em;

        String jpql = "SELECT e FROM Estudiante e WHERE e.LU = :numLibreta";

        try {
            Estudiante estudiante = this.em.createQuery(jpql, Estudiante.class).
                    setParameter("numLibreta", numLibreta).getSingleResult();
            return estudiante;
        }catch (Exception e){
            throw new RuntimeException("Error al obtener el estudiante con ese numero de libreta", e);
        }
    }

    @Override
    public List<Estudiante> getEstudiantesByGenero(String genero) {
        String jpql = "SELECT e FROM Estudiante e WHERE e.genero =  :genero";

        try {
            List<Estudiante> estudiantes = this.em.createQuery(jpql, Estudiante.class)
                    .setParameter("genero", genero).getResultList();
            return estudiantes;
        } catch (Exception e) {
            throw new RuntimeException("Error al obtener la lista de estudiantes por género.", e);
        }
    }

    /*@Override
    public List<EstudianteDTO> getEstudiantesByCiudad(Ciudad ciudad) {
        return null;
        Devolver lista de EstudianteDTO
    }*/
}
