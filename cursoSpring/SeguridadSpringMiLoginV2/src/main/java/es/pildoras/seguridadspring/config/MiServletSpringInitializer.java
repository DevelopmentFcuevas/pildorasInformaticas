package es.pildoras.seguridadspring.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

/*
 * Esta Clase es nuestro Servlet*/
public class MiServletSpringInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

	@Override
	protected Class<?>[] getRootConfigClasses() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected Class<?>[] getServletConfigClasses() {
		return new Class[] {App.class};//se indica la Clase donde se encuentra toda la configuracion
	}

	@Override
	protected String[] getServletMappings() {
		return new String[] {"/"};//se especifica el Mapeo del Servlet, en este caso, la raiz..
	}

}
