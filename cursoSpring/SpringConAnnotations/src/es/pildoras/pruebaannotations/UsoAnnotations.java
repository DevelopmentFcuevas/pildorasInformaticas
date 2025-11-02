package es.pildoras.pruebaannotations;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UsoAnnotations {

	public static void main(String[] args) {
		// leer el xml de configuracion
		ClassPathXmlApplicationContext contexto = new ClassPathXmlApplicationContext("applicationContext.xml");
		
		// pedir un bean al contenedor
		//Empleados antonio = (Empleados) contexto.getBean("ComercialExperimentado", Empleados.class);
		Empleados antonio = (Empleados) contexto.getBean("comercialExperimentado", Empleados.class);
		
		// usar el bean
		System.out.println(antonio.getInforme());
		
		System.out.println(antonio.getTareas());
		
		// cerrar el contexto
		contexto.close();
	}

}
