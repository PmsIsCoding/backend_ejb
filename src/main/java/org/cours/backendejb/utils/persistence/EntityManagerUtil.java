package org.cours.backendejb.utils.persistence;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManagerUtil {
    private static final String LOCAL_PERSISTENCE_UNIT = "commercePU-local";

    private static final EntityManagerFactory emf =
        Persistence.createEntityManagerFactory(LOCAL_PERSISTENCE_UNIT);
    
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
    
    public static void closeEntityManagerFactory() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
