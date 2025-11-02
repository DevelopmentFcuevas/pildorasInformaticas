package es.pildoras.IoC;

public class JefeEmpleado implements Empleados {
	
	
	//Creacion de campo tipo creacionInforme (interfaz)
	private CreacionInformes creacionInformes;
	//Con esto hemos creado la Inyeccion de dependencias
	public JefeEmpleado(CreacionInformes creacionInformes) {
		//Creacion de constructor que inyecta la dependencia
		this.creacionInformes = creacionInformes;
	}

	public String getTareas() {
		return "Gestiono las cuestiones relativas a mis empleados de seccion";
	}

	@Override
	public String getInforme() {
		return "Informe presentado por el Jefe con arreglos: " + creacionInformes.getInforme();
	}

	@Override
	public String getEmail() {
		// TODO Auto-generated method stub
		return null;
	}
	
}
