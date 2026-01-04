 package ManyToMany;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="answer")
public class Answer {
 @Id
 @GeneratedValue(strategy= GenerationType.IDENTITY)
 private int id;
	
 @Column(name="answername")
 private String answername;
 @Column(name="postedby")
 private String postedby;
 public int getId() {
  return id;
 }
 public void setId(int id) {
  this.id = id;
 }
 public String getAnswername() {
  return answername;
 }
 public void setAnswername(String answername) {
  this.answername = answername;
 }
 public String getPostedby() {
  return postedby;
 }
 public void setPostedby(String postedby) {
  this.postedby = postedby;
 }
}
	
  
  