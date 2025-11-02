package es.pildoras.IoC;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UsoEmpleados {

	public static void main(String[] args) {

		/*
		 * De esta forma se puede hacer sin usar un contenedor de spring
		 * 
		// Creacion de objetos de tipo Empleado
		//JefeEmpleado empleado1 = new JefeEmpleado();
		
		//Empleados empleado1 = new JefeEmpleado();
		
		//Empleados empleado1 = new SecretarioEmpleado();
		
		Empleados empleado1 = new DirectorEmpleado();
		
		
		// Uso de los objetos creados
		System.out.println(empleado1.getTareas());
		*/
		
		
		// Aqui hay cuatro(4) pasos a seguir para poder utilizar este 
		//contenedor spring, el primero de ellos es crear un contexto, 
		//creando un objeto o instancia perteneciente a la 
		//Clase ClassPathXmlApplicationContext. O en otras palabras
		//cargar el archivo xml.
		//El segundo paso consiste en pedirle al archivo xml el bean, 
		//el objeto.
		//El tercer paso es utilizar este objeto.
		//El cuarto y ultimo paso, es una vez que ya hemos utilizado
		//el archivo XML y lo hemos dicho que nos de el Bean y ya 
		//hemos terminado, hay que cerrar el contexto.
		
		
		//1. Cargar archivo XML
		ClassPathXmlApplicationContext contexto = new ClassPathXmlApplicationContext("applicationContext.xml");
		
		//2. Pedir el Bean.
		Empleados juan = (Empleados) contexto.getBean("miEmpleado", Empleados.class);
		
		//3. Utilizar el Bean.
		System.out.println(juan.getTareas());
		
		
		
		
		//Crear Inyeccion de dependencias utilizando un Constructor...
		System.out.println(juan.getInforme());
		
		
		//Crear Inyeccion de dependencias utilizando un Setter...(vt10)
		//Pedir el Bean.
		Empleados maria = (Empleados) contexto.getBean("miSecretarioEmpleado", Empleados.class);
		System.out.println(maria.getTareas());
		System.out.println(maria.getInforme());
		
		
		//Crear Inyeccion de dependencias utilizando Getter&&Setter
		//SecretarioEmpleado pedro = (SecretarioEmpleado) contexto.getBean("miSecretarioEmpleado", SecretarioEmpleado.class);
		//System.out.println(pedro.getEmail());
		
		
		//4. Cerrar el XML
		contexto.close();
	}

}
