package org.example.service;

import org.example.DAO.CiudadDAO;
import org.example.entities.Ciudad;
import org.example.repository.AbstractDAOFactory;

public class CiudadService {

    private CiudadDAO ciudadDAO;

    public CiudadService() {
        AbstractDAOFactory factory = AbstractDAOFactory.getDAOFactory(AbstractDAOFactory.MYSQL_JPA_FACTORY);
        assert factory != null;
        this.ciudadDAO = factory.getCiudadDAO();
    }

    public void addCiudad(Ciudad ciudad) {
        try {
            this.ciudadDAO.addCiudad(ciudad);
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al guardar la ciudad.", e);
        }
    }

    public Ciudad getCiudad(int id) {
        Ciudad ciudad = this.ciudadDAO.getCiudadById(id);
        return ciudad;
    }

    public Ciudad getCiudadByNombre(String nombreCiudad) {
        
        if (nombreCiudad == null || nombreCiudad.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la ciudad no puede ser vacío.");
        }
        return this.ciudadDAO.getCiudadByNombre(nombreCiudad);
    }
}
