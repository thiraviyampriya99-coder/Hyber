 package ManyToOne;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class App3 {
 public static void main(String[] args) {
  Configuration cf = new Configuration();
  cf.configure("hibernate3.cfg.xml");
  SessionFactory factory = cf.buildSessionFactory();
  Session session= factory.openSession();
  Transaction tx = session.beginTransaction();
  
    

  Employee e1 = new Employee();

  e1.setName("Suji");

  e1.setEmail("suji@gmail.com");

  

  Employee e2 = new Employee();

  e2.setName("priya");

  e2.setEmail("priya@gmail.com");

  

  Employee e3 = new Employee();

  e3.setName("vel");

  e3.setEmail("vel@gmail.com");

  

  Employee e4 = new Employee();

  e4.setName("Vijay");

  e4.setEmail("vijay@gmail.com");

  

  Address address1 = new Address();

  address1.setAddressLine("39c/1,Sector-3");

  address1.setCity1("Noida");

  address1.setCountry("India");

  address1.setPincode("201301");
  address1.setState("up");

  

  Address address2 = new Address();

  address2.setAddressLine("Annanagar");

  address2.setCity1("madurai");

  address2.setCountry("India");

  address2.setPincode("625020");

  address2.setState("TamilNadu");

  

  e1.setAddress(address1);

  e2.setAddress(address1);

  

  e3.setAddress(address2);

  e4.setAddress(address2);

  

  session.persist(e1);

  session.persist(e2);

  session.persist(e3);

  session.persist(e4);

  

  tx.commit();

  session.close();

  factory.close();
  
  
  
  }
}




  