package OneToOne;
import org.hibernate.Session;

import org.hibernate.SessionFactory;

import org.hibernate.Transaction;

import org.hibernate.cfg.Configuration;
public class App {
    public static void main(String[] args) {
  
	
        Configuration config = new Configuration();

        config.configure("hibernate1.cfg.xml");
        SessionFactory sessionFactory = config.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction txn = session.beginTransaction();
        Movies m = new Movies();

        Songs s = new Songs();
        m.setMovie_name("Mayakam Enna");

        m.setActor("Dhanush");

        m.setActress("Richa");

        session.persist(m);

        s.setSong_name("Pirai Thedum ");

        s.setSinger("Saindhavi,GV");

        s.setMusicDirector("GV");

        s.setMn(m);

        session.persist(s);
        txn.commit();

        session.close();

        sessionFactory.close();
        System.out.println("Data inserted successfully!");

    }

}


