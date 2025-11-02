package es.pildoras.IoC;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UsoDemoSingletonPrototype {

	public static void main(String[] args) {
		
		//1. Cargar archivo XML de configuracion.
		ClassPathXmlApplicationContext contexto = new ClassPathXmlApplicationContext("applicationContext2.xml");
	
		//2. Peticion de Beans al contenedor Spring
		SecretarioEmpleado maria = (SecretarioEmpleado) contexto.getBean("miSecretarioEmpleado", SecretarioEmpleado.class);
		
		SecretarioEmpleado pedro = (SecretarioEmpleado) contexto.getBean("miSecretarioEmpleado", SecretarioEmpleado.class);
		
		SecretarioEmpleado manolo = (SecretarioEmpleado) contexto.getBean("miSecretarioEmpleado", SecretarioEmpleado.class);
		
		SecretarioEmpleado juan = (SecretarioEmpleado) contexto.getBean("miSecretarioEmpleado", SecretarioEmpleado.class);
		
		SecretarioEmpleado ana = (SecretarioEmpleado) contexto.getBean("miSecretarioEmpleado", SecretarioEmpleado.class);
		
		System.out.println(maria);
		
		System.out.println(pedro);
		
		System.out.println(manolo);
		
		System.out.println(juan);
		
		System.out.println(ana);
		
		/*if (maria == pedro) {
			System.out.println("Apuntan al mismo objeto");
		} else {
			System.out.println("No se trata del mismo objeto");
		}*/
	}

}
