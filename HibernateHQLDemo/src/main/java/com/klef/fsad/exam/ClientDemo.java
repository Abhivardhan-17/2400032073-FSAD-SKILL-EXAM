package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

public static void main(String[] args) {

	SessionFactory sf = new Configuration()
			.configure("hibernate.cfg.xml")
			.addAnnotatedClass(Service.class)
			.buildSessionFactory();

Session s = sf.openSession();
s.beginTransaction();

Service ser = new Service();
ser.name="Ravi";
ser.date="10-03-2026";
ser.status="Pending";

s.persist(ser);

s.getTransaction().commit();
s.close();
}
}