package org.example.repository.MySQL;

import org.example.DAO.CarreraDAO;
import org.example.dto.CarreraInscriptosDTO;
import org.example.entities.Carrera;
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
    public List<CarreraInscriptosDTO> getCarrerasByInscriptos() {
        String jpql = "SELECT NEW org.example.dto.CarreraInscriptosDTO(i.carrera.nombreCarrera, COUNT(i)) " +
                "FROM Inscripcion i " +
                "GROUP BY i.carrera.nombreCarrera " +
                "ORDER BY COUNT(i) DESC";

        try {
            List<CarreraInscriptosDTO> resultados = this.em.createQuery(jpql, CarreraInscriptosDTO.class)
                    .getResultList();
            return resultados;

        } catch (Exception e) {
            throw new RuntimeException("Error al obtener carreras por inscriptos.", e);
        }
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

    @Override
    public void addCarrera(Carrera carrera) {
        EntityTransaction et = this.em.getTransaction();
        try {
            et.begin();
            this.em.persist(carrera);
            et.commit();
        } catch (Exception e) {
            if (et != null && et.isActive()) {
                et.rollback();
            }
            throw new RuntimeException("Error al dar de alta la carrera: " + carrera.getNombreCarrera(), e);
        }
    }

    @Override
    public List<Object[]> getReporteInscritosEgresados() {
        String jpql =
                "SELECT " +
                        "c.nombreCarrera, " +
                        "ec.inscripcion AS anio, " +
                        "COUNT(ec) AS totalInscriptos, " +
                        "SUM(CASE WHEN ec.graduacion > 0 THEN 1 ELSE 0 END) AS totalEgresados " +
                        "FROM EstudianteCarrera ec " +
                        "JOIN Carrera c ON ec.id_carrera = c.id " +
                        "GROUP BY c.nombreCarrera, ec.inscripcion " +
                        "ORDER BY c.nombreCarrera ASC, ec.inscripcion ASC";

        return em.createQuery(jpql, Object[].class).getResultList();
    }
}


