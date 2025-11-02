package com.example.api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.api.entities.Persona;
import com.example.api.repository.PersonaRepo;

@Service
public class PersonaService {
	@Autowired  
	PersonaRepo personaRepo;
	
	//get all personas
	public List<Persona> getAllPersonas() {
		List<Persona> personas = new ArrayList<Persona>();
		personaRepo.findAll().forEach(persona -> personas.add(persona));  
		return personas;  
	}
	
}
