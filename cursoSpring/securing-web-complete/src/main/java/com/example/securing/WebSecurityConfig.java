package com.example.securing;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {
	
	/*
	 * Esta configuración de seguridad 
	 * (de src/main/java/com/example/securingweb/WebSecurityConfig.java) 
	 * garantiza que solo los usuarios autenticados puedan ver 
	 * la view hello.html
	 *  
	 * La Clase WebSecurityConfig tiene la anotacion @EnableWebSecurity para 
	 * habilitar el soporte de seguridad web de Spring Security y 
	 * proporcionar la integración de Spring MVC. También expone dos beans 
	 * para establecer algunos detalles para la configuración de 
	 * seguridad web.
	 * 
	 * */

	
	
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		/*
		* El "bean" SecurityFilterChain define qué rutas de URL deben 
		* protegerse y cuáles no. Específicamente, las rutas "/, /home" están 
		* configuradas para no requerir ninguna autenticación. Todas las demás 
		* rutas deben ser autenticadas.
		*/
		http
			.authorizeHttpRequests((requests) -> requests
				.antMatchers("/", "/home").permitAll() //para estas dos rutas se pueden ver sin restriccion sus views.
				.anyRequest().authenticated()
			)
			.formLogin((form) -> form
				.loginPage("/login")
				.permitAll()
			)
			.logout((logout) -> logout.permitAll());

		return http.build();
	}

	@Bean
	public UserDetailsService userDetailsService() {
		/*  
		 * El "bean" UserDetailsService configura un almacén de usuarios en
		 * memoria con un solo usuario. Ese usuario recibe un nombre de 
		 * usuario: user, una contraseña: passwordy un rol de USER.
		 * */
		UserDetails user =
			 User.withDefaultPasswordEncoder()
				.username("user")
				.password("password")
				.roles("USER")
				.build();

		return new InMemoryUserDetailsManager(user);
	}
	
}