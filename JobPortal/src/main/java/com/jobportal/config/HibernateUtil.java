package com.jobportal.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class HibernateUtil {
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("jobPortalUnit");
    //method to get entity manager
    public static EntityManager getEntityManager(){
        return emf.createEntityManager();
    }
    //optional: close factory
    public static void closeFactory(){
        if(emf!=null&&emf.isOpen()){
            emf.close();
        }
    }
}
