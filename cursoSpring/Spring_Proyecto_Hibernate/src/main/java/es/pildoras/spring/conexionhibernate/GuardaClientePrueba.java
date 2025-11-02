package es.pildoras.spring.conexionhibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class GuardaClientePrueba {

	public static void main(String[] args) {
		SessionFactory miFactory = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Clientes.class).buildSessionFactory();
	
		Session miSession = miFactory.openSession();
		
		try {
			Clientes cliente1 = new Clientes("Juan", "Diaz", "Gran via");
			miSession.beginTransaction();
			miSession.save(cliente1);
			miSession.getTransaction().commit();
			System.out.println("Registro insertado correctamente!");
			miSession.close();
		} finally {
			miFactory.close();
		}
		
	}
	
}
