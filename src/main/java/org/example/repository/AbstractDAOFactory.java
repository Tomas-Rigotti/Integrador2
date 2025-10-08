package org.example.repository;

import org.example.DAO.*;

public abstract class AbstractDAOFactory {
    public static final int MYSQL_JPA_FACTORY = 1;

    public abstract EstudianteDAO getEstudianteDAO();
    public abstract InscripcionDAO getInscripcionDAO();
    public abstract CarreraDAO getCarreraDAO();
    public abstract CiudadDAO getCiudadDAO();
    public abstract EstudianteCarreraDAO getEstudianteCarreraDAO();

    public static AbstractDAOFactory getDAOFactory(int factoryType) {
        switch (factoryType) {
            case MYSQL_JPA_FACTORY:
                return MySQLDaoFactory.getInstance();
            default:
                return null;
        }
    }


}
