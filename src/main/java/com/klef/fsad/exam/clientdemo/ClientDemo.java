package com.klef.fsad.exam.clientdemo;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import com.klu.fsad.exam.Department;

import java.util.Date;

public class ClientDemo 
{
 public static void main(String[] args) 
 {
  SessionFactory sf = new Configuration()
    .configure()
    .addAnnotatedClass(Department.class)
    .buildSessionFactory();

  Session s = sf.openSession();

  // INSERT
  Transaction t1 = s.beginTransaction();
  Department d = new Department();
  d.setName("CSE");
  d.setDescription("Computer Science");
  d.setDate(new Date());
  d.setStatus("Active");
  s.save(d);
  t1.commit();

  System.out.println("Inserted ID: " + d.getId());

  // DELETE
  Transaction t2 = s.beginTransaction();
  Department del = s.get(Department.class, d.getId());
  if(del != null)
  {
   s.delete(del);
   System.out.println("Deleted Successfully");
  }
  t2.commit();

  s.close();
  sf.close();
 }
}