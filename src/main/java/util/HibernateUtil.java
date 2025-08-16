package util;


import entity.Location;
import entity.WeatherData;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    //eshte nje objekt qe krijon dhe menaxhon sesionet ne hibernate
    //Session --> nje lidhje me bazen e te dhenave dhe perdoret per te
    //realizur operacione si save,update delete ose search

    private static SessionFactory sessionFactory;

    //blloku statik ekzekutohet vetem nje here
    //kur inicializohet Hibernate
    static {
        try {
            //thirrjen e metodes configure() per te lexuar file-in hibernate
            //i cili permban te gjitha konfiguriemt e hibernate
            sessionFactory = new Configuration().configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Location.class)
                    .addAnnotatedClass(WeatherData.class)
                    //shtojne klasat qe kane anotation @Entity ose @Table
                    .buildSessionFactory();
        } catch (Throwable ex) {
            throw new ExceptionInInitializerError(ex);
        }

    }

    //hapja e nje sessioni te ri
    public static Session getSession() {
        return sessionFactory.openSession();

    }

    // mbyllja
    public static void shutdown() {
        sessionFactory.close();
    }
}

