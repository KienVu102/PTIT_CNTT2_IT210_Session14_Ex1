package com.example.session14_ex1;

import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HibernateUtils {

    private static SessionFactory sessionFactory;

    @Autowired
    public void setEntityManagerFactory(EntityManagerFactory entityManagerFactory) {
        HibernateUtils.sessionFactory = entityManagerFactory.unwrap(SessionFactory.class);
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}