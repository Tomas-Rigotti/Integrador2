package org.example.repository.MySQL;

import org.example.DAO.InscripcionDAO;
import org.example.dto.ReporteDTO;
import org.example.entities.Estudiante;
import org.example.entities.Inscripcion;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

public class InscripcionDAOMySQL implements InscripcionDAO {
    private static volatile InscripcionDAOMySQL instance;
    private javax.persistence.EntityManager em;

    private InscripcionDAOMySQL(javax.persistence.EntityManager em) {
        this.em = em;
    }

    public static InscripcionDAOMySQL getInstance(EntityManager em) {
        return instance == null ? instance = new InscripcionDAOMySQL(em) : instance;
    }

    /*@Override
    public void matricularEstudiante(Inscripcion inscripcion) {
        EntityManager em = this.em;
        EntityTransaction et = em.getTransaction();

        try{
            et.begin();
            em.persist(inscripcion);
            et.commit();
        }catch(Exception e){
            if(et.isActive()){
                et.rollback();
            }
            throw new RuntimeException("Erorr al matricular al estudiante", e);
        }
    }*/

    @Override
    public List<Estudiante> getEstudiantesPorCarreraYCiudad(int idCarrera, String nombreCiudad) {

        String jpql = "SELECT i.estudiante FROM Inscripcion i " +
                "WHERE i.carrera.idCarrera = :carreraId " +
                "AND i.estudiante.ciudad.nombreCiudad = :nombreCiudad";

        try {
            List<Estudiante> estudiantes = this.em.createQuery(jpql, Estudiante.class)
                    .setParameter("carreraId", idCarrera)
                    .setParameter("nombreCiudad", nombreCiudad)
                    .getResultList();

            return estudiantes;

        } catch (Exception e) {
            throw new RuntimeException("Error al obtener estudiantes por carrera y ciudad.", e);
        }
    }

    //Usado para matricular estudiante
    @Override
    public void guardar(Inscripcion inscripcion) {
        EntityTransaction et = this.em.getTransaction();
        try{
            et.begin();
            this.em.persist(inscripcion);
            et.commit();
        }catch(Exception e){
            throw new RuntimeException("Erorr al guardar al inscripcion", e);
        }
    }

    @Override
    public ReporteDTO getReporte() {
        //Falta
        return null;
    }
}
