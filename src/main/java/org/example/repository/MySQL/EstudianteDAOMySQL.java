package org.example.repository.MySQL;

import java.util.*;

import org.example.DAO.EstudianteDAO;
import org.example.dto.EstudianteDTO;
import org.example.entities.Ciudad;
import org.example.entities.Estudiante;
import org.example.utils.Genero;

import javax.persistence.EntityManager;


public class EstudianteDAOMySQL implements EstudianteDAO {

    private static volatile EstudianteDAOMySQL instance;
    private javax.persistence.EntityManager em;

    private EstudianteDAOMySQL(javax.persistence.EntityManager em) {
        this.em = em;
    }

    public static EstudianteDAOMySQL getInstance(EntityManager em) {
        return instance == null ? instance = new EstudianteDAOMySQL(em) : instance;
    }


    @Override
    public void addEstudiante(Estudiante estudiante) {
        //Completar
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
    public List<EstudianteDTO> getEstudiantesByGenero(Genero genero) {
        return null;
        //Devolver lista de EstudianteDTO
    }

    @Override
    public List<EstudianteDTO> getEstudiantesByCiudad(Ciudad ciudad) {
        return null;
        //Devolver lista de EstudianteDTO
    }
}
