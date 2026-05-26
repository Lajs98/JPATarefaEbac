package br.com.lsantos.util;

import jakarta.persistence.*;

public class JPAUtil {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("carros");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
