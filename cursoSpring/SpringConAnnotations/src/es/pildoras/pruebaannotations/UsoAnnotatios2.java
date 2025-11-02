package es.pildoras.pruebaannotations;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UsoAnnotatios2 {
	
	public static void main(String[] args) {
		// leer el xml de configuracion
		ClassPathXmlApplicationContext contexto = new ClassPathXmlApplicationContext("applicationContext.xml");
				
		// pedir beans al contenedor
		Empleados antonio = (Empleados) contexto.getBean("comercialExperimentado", Empleados.class);
		
		Empleados lucia = (Empleados) contexto.getBean("comercialExperimentado", Empleados.class);
		
		//¿apuntan al mismo objeto en memoria?
		if (antonio == lucia) {
			System.out.println("Apuntan al mismo lugar en memoria");
		} else {
			System.out.println("No apuntan al mismo lugar en memoria");
		}
		
	}
	
}
