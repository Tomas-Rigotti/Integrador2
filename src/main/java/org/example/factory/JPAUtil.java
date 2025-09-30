package org.example.factory;

import javax.persistence.*;

public class JPAUtil {
    private static final EntityManagerFactory emf;

    static {
        emf = Persistence.createEntityManagerFactory("integrador2");
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
