package es.pildoras.IoC;

public class DirectorEmpleado implements Empleados {
	
	//Creacion de campo tipo creacionInforme (interfaz)
	private CreacionInformes creacionInformes;
	
	//metodo init. Ejecutar tareas antes de que el bean este disponible
	public void metodoInicial() {
		System.out.println("Dentro del metodo init. Aqui irian las tareas a ejecutar antes de que el bean este listo");
	}
	
	//Con esto hemos creado la Inyeccion de dependencias
	public DirectorEmpleado(CreacionInformes creacionInformes) {
		//Creacion de constructor que inyecta la dependencia
		this.creacionInformes = creacionInformes;
	}
	
	@Override
	public String getTareas() {
		return "Gestionar la plantilla de la empresa";
	}

	@Override
	public String getInforme() {
		return "Informe creado por el Director: " + creacionInformes.getInforme();
	}

	@Override
	public String getEmail() {
		// TODO Auto-generated method stub
		return null;
	}
	
	//metodo destroy. Ejecutar tareas despues de que el bean haya sido utilizado
	public void metodoFinal() {
		System.out.println("Dentro del metodo destroy. Aqui irian las tareas a ejecutar despues de que muera el bean");
	}
	

}
