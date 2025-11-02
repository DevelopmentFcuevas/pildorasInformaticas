package com.example.securing;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MvcConfig implements WebMvcConfigurer {
	/* 
	 * Esta aplicación web está basada en Spring MVC. Se debe 
	 * configurar Spring MVC y configurar los controladores de vista 
	 * para exponer estas plantillas.
	 * La siguiente lista(src/main/java/com/example/securingweb/MvcConfig.java) 
	 * de esta Clase, configura Spring MVC en esta aplicación.
	 * 
	 * */
	public void addViewControllers(ViewControllerRegistry registry) {
		registry.addViewController("/home").setViewName("home");
		registry.addViewController("/").setViewName("home");
		registry.addViewController("/hello").setViewName("hello");
		registry.addViewController("/login").setViewName("login");
	}
	/*
	 * 
	 * */
}