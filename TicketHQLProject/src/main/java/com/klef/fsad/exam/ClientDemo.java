package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

public static void main(String[] args) {

SessionFactory sf = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

Session session = sf.openSession();   // ← This line was missing

Transaction tx = session.beginTransaction();

Ticket t = new Ticket(101,"Rahul","10-03-2026","Booked","Hyderabad","Vijayawada");

session.save(t);

tx.commit();

System.out.println("Record Inserted");

Transaction tx2 = session.beginTransaction();

String hql = "update Ticket set name=?1,status=?2 where id=?3";

Query q = session.createQuery(hql);

q.setParameter(1,"Ravi");
q.setParameter(2,"Confirmed");
q.setParameter(3,101);

q.executeUpdate();

tx2.commit();

System.out.println("Record Updated");

session.close();
}
}