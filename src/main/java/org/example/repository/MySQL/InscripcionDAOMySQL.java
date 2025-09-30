package org.example.repository.MySQL;

import org.example.DAO.InscripcionDAO;
import org.example.dto.ReporteDTO;
import org.example.entities.Carrera;
import org.example.entities.Estudiante;

import javax.persistence.EntityManager;

public class InscripcionDAOMySQL implements InscripcionDAO {
    private static volatile InscripcionDAOMySQL instance;
    private javax.persistence.EntityManager em;

    private InscripcionDAOMySQL(javax.persistence.EntityManager em) {
        this.em = em;
    }

    public static InscripcionDAOMySQL getInstance(EntityManager em) {
        return instance == null ? instance = new InscripcionDAOMySQL(em) : instance;
    }

    @Override
    public void matricularEstudiante(Estudiante estudiante, Carrera carrera) {
        //Falta
    }

    @Override
    public ReporteDTO getReporte() {
        //Falta
        return null;
    }
}
