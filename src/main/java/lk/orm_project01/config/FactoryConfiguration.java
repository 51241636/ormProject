package lk.orm_project01.config;

import lk.orm_project01.entity.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.io.InputStream;
import java.util.Properties;

public class FactoryConfiguration {

    private static FactoryConfiguration factoryConfiguration;
    private SessionFactory sessionFactory;

    private FactoryConfiguration() {

        try {
            Properties props = new Properties();

            InputStream is = getClass()
                    .getClassLoader()
                    .getResourceAsStream("hib.properties");
            if(is == null) {
                System.out.println("hib.properties resource not found");
            }else {
                System.out.println("hib.properties resource found");
            }

            props.load(is);

            Configuration cfg = new Configuration();
            cfg.setProperties(props);
            System.out.println("SessionFactory building...");
            cfg.addAnnotatedClass(Patient.class);
            cfg.addAnnotatedClass(PatientProgramme.class);
            cfg.addAnnotatedClass(TheropyProgramme.class);
            cfg.addAnnotatedClass(Payment.class);
            cfg.addAnnotatedClass(Therapist.class);
            cfg.addAnnotatedClass(TherapistProgramme.class);
            cfg.addAnnotatedClass(TheropySession.class);
            cfg.addAnnotatedClass(Register.class);
            System.out.println("SessionFactory  not building...");

            sessionFactory = cfg.buildSessionFactory();


        } catch (Exception e) {
        e.printStackTrace();
        throw new RuntimeException("SessionFactory creation failed!", e); // Add this
    }
    }

    public static FactoryConfiguration getFactoryConfiguration() {
        return factoryConfiguration == null
                ? factoryConfiguration = new FactoryConfiguration()
                : factoryConfiguration;
    }

    public Session getSessionFactory() {
        return sessionFactory.openSession();
    }
}