package org.example.repository.MySQL;


import org.example.DAO.CiudadDAO;
import org.example.entities.Ciudad;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

public class CiudadDAOMySQL implements CiudadDAO {
    private EntityManager em;
    private static volatile CiudadDAOMySQL instance;

    public CiudadDAOMySQL(EntityManager em) {
        this.em = em;
    }

    public static CiudadDAOMySQL getInstance(EntityManager em) {
        return instance == null ? instance = new CiudadDAOMySQL(em) : instance;
    }

    @Override
    public Ciudad getCiudadById(int id) {
        return this.em.find(Ciudad.class, id);
    }

    @Override
    public Ciudad getCiudadByNombre(String nombreCiudad) {
        String jpql = "SELECT c FROM Ciudad c WHERE c.nombreCiudad = :nombre";
        try {
            return this.em.createQuery(jpql, Ciudad.class)
                    .setParameter("nombre", nombreCiudad)
                    .getSingleResult();
        } catch (javax.persistence.NoResultException e) {
            return null;
        } catch (Exception e) {
            throw new RuntimeException("Error al buscar ciudad por nombre", e);
        }
    }

    @Override
    public void addCiudad(Ciudad ciudad) {
        EntityTransaction et = this.em.getTransaction();
        try {
            et.begin();
            this.em.persist(ciudad);
            et.commit();
        } catch (Exception e) {
            if (et != null && et.isActive()) {
                et.rollback();
            }
            throw new RuntimeException("Error al dar de alta la ciudad: " + ciudad.getNombreCiudad(), e);
        }
    }
}
