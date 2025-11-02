package es.pildoras.pruebaannotations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

//@Component("ComercialExperimentado")
@Component
@Scope("prototype")
public class ComercialExperimentado implements Empleados {
	
	@Autowired
	@Qualifier("informeFinancieroTrim2") //bean Id que debe utilizar
	private CreacionInformeFinanciero nuevoInforme;
	
	public ComercialExperimentado () {
		
	}
	
	//@Autowired
	//public ComercialExperimentado(CreacionInformeFinanciero nuevoInforme) {
	//	this.nuevoInforme = nuevoInforme;
	//}
	
	@Autowired
	public void setNuevoInforme(CreacionInformeFinanciero nuevoInforme) {
		this.nuevoInforme = nuevoInforme;
	}

	@Override
	public String getTareas() {
		return "vender, vender y vender mas!";
	}

	@Override
	public String getInforme() {
		//return "Informe generado por el comercial";
		
		return nuevoInforme.getInformeFinanciero();
	}

}
