 package ManyToMany;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import jakarta.transaction.Transaction;

public class App4 {
 public static void main(String[] args) {
 Configuration cfg = new Configuration();
 cfg.configure("hibernate4.cfg.xml");
 Session session = cfg.buildSessionFactory().openSession();
  
 //Create Answers
 Answer ans1 = new Answer();
 ans1.setAnswername("Java is a programming language");
 ans1.setPostedby("vel");
	
 Answer ans2 = new Answer();
 ans2.setAnswername("Java is a platform independent");
 ans2.setPostedby("Sam");
	
 Answer ans3 = new Answer();
 ans3.setAnswername("Servlet is an Interface");
 ans3.setPostedby("John");
	
 Answer ans4 = new Answer();
 ans4.setAnswername("Servlet is an API");
 ans4.setPostedby("Arun");
	
	
 //Create Questions
 Question q1 = new Question();
  q1.setQname("What is Java?");
 ArrayList<Answer> list1 = new ArrayList<>();
 list1.add(ans1);
 list1.add(ans2);
 q1.setAnswers(list1);
	
 Question q2 = new Question();
  q2.setQname("What is Servlet?");
 ArrayList<Answer> list2 = new ArrayList<>();
 list2.add(ans3);
 list2.add(ans4);
 q2.setAnswers(list2);
	

	
 org.hibernate.Transaction t = session.beginTransaction();
 session.save(q1);
 session.save(q2);
 t.commit();
	
	
 session.close();
 System.out.println("Data add Successfully"); 
 }
}