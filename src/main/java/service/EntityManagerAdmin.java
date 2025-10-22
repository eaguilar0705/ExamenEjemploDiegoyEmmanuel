package service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManagerAdmin {
    private static EntityManager entityManager;

    private EntityManagerAdmin() {}

    public static EntityManager getInstance() {
        if (entityManager == null) {
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("DEMOJPA");
            entityManager = emf.createEntityManager();
        }
        return entityManager;
    }
}
