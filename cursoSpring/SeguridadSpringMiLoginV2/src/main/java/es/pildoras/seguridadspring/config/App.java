package es.pildoras.seguridadspring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "es.pildoras.seguridadspring")
public class App 
{
	/*
	 * Esta Clase se encarga de devolvernos la primera vista del proyecto.
	 * @EnableWebMvc: se usa para especificar que vamos a utilizar el
	 * Modelo, Vista, Controlador.
	 * @ComponentScan: se usa para especificar donde se encuentran
	 * nuestros componentes, lo que hace es "escanear" los directorios
	 * de esta aplicacion.
	 * 
	 * @Bean ViewResolver: Especifica a nuestra aplicacion que debe devolvernos
	 * las vistas correspondientes. ViewResolver se encarga de resolver las
	 * vistas.
	 * */
	@Bean
	public ViewResolver viewResolver() {
		/*
		 * En la variable "viewResolver" se almacena la vista que queremos
		 * que nos devuelva. Hay que indicar la ruta donde se van a almacenar
		 * nuestras vistas y tambien hay que indicarle la extension que van
		 * a tener esas vistas, en este caso seran archivos JSP.
		 * */
		InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
		viewResolver.setPrefix("/WEB-INF/views/"); //ruta del directorio de las vistas.
		viewResolver.setSuffix(".jsp");//extension de las vistas.
		return viewResolver; //la vista que queremos que retorne...
	} 
}
