package klu.Hibernate_CRUD;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");

        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Employee e = new Employee();
        e.setId(1);
        e.setFn("wazir");
        e.setLn("varun");
        e.setBranch("CSE");

        session.save(e);

        tx.commit();
        session.close();
        factory.close();

        System.out.println("Record Inserted Successfully");
    }
}
