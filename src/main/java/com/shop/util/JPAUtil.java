package com.shop.util;

import jakarta.persistence.*;

public class JPAUtil {

    private static final EntityManagerFactory emf =
        Persistence.createEntityManagerFactory("shopPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}