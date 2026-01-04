package OneToMany;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App2 {

    public static void main(String[] args) {
        Configuration con = new Configuration();
        con.configure("hibernate2.cfg.xml");
        SessionFactory factory = con.buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Actor a1 = new Actor();
        a1.setActor_name("Jenna Ortega");
        a1.setAge("22");
        a1.setSalary("$2 million");

        Actor a2 = new Actor();
        a2.setActor_name("Emma Myers");
        a2.setAge("23");
        a2.setSalary("$10 million");

        Actor a3 = new Actor();
        a3.setActor_name("Byeon Woo-seok");
        a3.setAge("33");
        a3.setSalary("$1 billion");

        Actor a4 = new Actor();
        a4.setActor_name("Kim Hye-yoon");
        a4.setAge("28");
        a4.setSalary("$1 billion");

        ArrayList<Actor> list1 = new ArrayList<>();
        list1.add(a1);
        list1.add(a2);

        ArrayList<Actor> list2 = new ArrayList<>();
        list2.add(a3);
        list2.add(a4);

        Mov2 M1 = new Mov2();
        M1.setMov2Name("Thalaivan Thalaivi");
        M1.setActor(list1);

        Mov2 M2 = new Mov2();
        M2.setMov2Name("3BHK");
        M2.setActor(list2);

        session.persist(M1);
        session.persist(M2);

        tx.commit();
        session.close();
        factory.close();
    }
}
