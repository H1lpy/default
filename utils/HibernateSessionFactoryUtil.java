package ru.demo.pm02_02.utils;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import ru.demo.pm02_02.model.Student;


public class HibernateSessionFactoryUtil {
    private static SessionFactory sessionFactory;
    private HibernateSessionFactoryUtil(){}

    public static SessionFactory getSessionFactory(){
        if(sessionFactory == null){
            try {
                Configuration configuration = new Configuration();
                configuration.configure("hibernate.cfg.xml");
                configuration.addAnnotatedClass(Student.class);
                sessionFactory = configuration.buildSessionFactory();
            } catch (Exception e){
                System.err.println("SessionFactory: " + e.getMessage());
            }
        }
        return sessionFactory;
    }
    public static void shutdown(){
        if(sessionFactory != null && !sessionFactory.isClosed()){
            sessionFactory.close();
        }
    }
}
