package com.example.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.api.entities.Persona;

@Repository
public interface PersonaRepo extends JpaRepository<Persona, Integer> {

}
