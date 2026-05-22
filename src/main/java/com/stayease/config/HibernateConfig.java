package com.stayease.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateConfig {

    private static final SessionFactory sessionFactory =
            buildSessionFactory();

    private static SessionFactory buildSessionFactory() {

        try {
            return new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed To Create SessionFactory",
                    e
            );
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}