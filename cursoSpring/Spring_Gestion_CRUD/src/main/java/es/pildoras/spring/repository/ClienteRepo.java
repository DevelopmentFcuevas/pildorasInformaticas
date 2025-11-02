package es.pildoras.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import es.pildoras.spring.entitys.Cliente;

public interface ClienteRepo extends JpaRepository<Cliente, Integer> {

}
