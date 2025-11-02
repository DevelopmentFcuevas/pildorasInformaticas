package es.pildoras.seguridadspring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ElControlador {
	
	@GetMapping("/")
	public String muestraInicio() {
		//nos mapea el archivo JSP que tiene que devolver.
		//@GetMapping: indica que se debe hacer un mapeo desde la raiz.
		return "inicio";
	}
	
	
	//agregar mapping a administradores
	/*@GetMapping("/administradores")
	public String muestraAdministradores() {
		return "administradores";
	}
	
	
	//agregar mapping a administradores
	@GetMapping("/acceso-denegado")
	public String muestraAccesoDenegado() {
		return "acceso-denegado";
	}
	
	
	//agregar mapping a ayudantes
	@GetMapping("/ayudantes")
	public String muestraAdyudantes() {
		return "ayudantes";
	}*/
	
}
