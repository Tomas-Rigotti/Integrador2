package org.example.repository;

import org.example.DAO.*;
import org.example.repository.MySQL.*;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class MySQLDaoFactory extends AbstractDAOFactory{
    private EntityManagerFactory emf;
    private final EntityManager em;
    private static volatile MySQLDaoFactory instance;

    private MySQLDaoFactory() {
        this.emf = Persistence.createEntityManagerFactory("integrador2");
        this.em = emf.createEntityManager();
    }

    public static MySQLDaoFactory getInstance() {
        if (instance == null) {
            synchronized (MySQLDaoFactory.class) {
                if (instance == null) {
                    instance = new MySQLDaoFactory();
                }
            }
        }
        return instance;
    }

    @Override
    public EstudianteDAO getEstudianteDAO() {
        return EstudianteDAOMySQL.getInstance(this.em);
    }

    @Override
    public InscripcionDAO getInscripcionDAO() {
        return InscripcionDAOMySQL.getInstance(this.em);
    }

    @Override
    public CarreraDAO getCarreraDAO() {
        return CarreraDAOMySQL.getInstance(this.em);
    }

    @Override
    public CiudadDAO getCiudadDAO() {
        return CiudadDAOMySQL.getInstance(this.em);
    }

    @Override
    public EstudianteCarreraDAO getEstudianteCarreraDAO() {
        return EstudianteCarreraDAOMySQL.getInstance(this.em);
    }
}
