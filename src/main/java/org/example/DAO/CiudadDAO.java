package org.example.DAO;

import org.example.entities.Ciudad;

public interface CiudadDAO {
    void addCiudad(Ciudad ciudad);

    Ciudad getCiudadById(int idCiudad);

    Ciudad getCiudadByNombre(String nombreCiudad);
}
