package es.pildoras.IoC;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UsoCicloVidaBean {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext contexto = new ClassPathXmlApplicationContext("applicationContext3.xml");
		
		//obtencion del bean
		Empleados juan = (Empleados) contexto.getBean("miEmpleado", Empleados.class);
		
		System.out.println(juan.getInforme());
		contexto.close();
	}
}
