package com.controlador;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SessionFactoryController {

    private static SessionFactoryController instancia;
    private SessionFactory sessionFactory;

    private SessionFactoryController() {
        this.sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
    }

    public static SessionFactoryController getInstance() {
        if (instancia == null) {
            synchronized (SessionFactoryController.class) {
                if (instancia == null) {
                    instancia = new SessionFactoryController();
                }
            }
        }
        return instancia;
    }

    public SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public void close() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}

