package es.pildoras.spring.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.pildoras.spring.entitys.Cliente;
import es.pildoras.spring.repository.ClienteRepo;

@Service
public class ClienteServiceImpl {

	@Autowired  
	ClienteRepo clienteRepo;
	
	//getting all clientes record by using the method findaAll() of CrudRepository
	public List<Cliente> getAllClientes() { 
		List<Cliente> clientes = new ArrayList<Cliente>();
		clienteRepo.findAll().forEach(cliente -> clientes.add(cliente));  
		return clientes;  
	}
	
	//getting a specific record by using the method findById() of CrudRepository  
	public Cliente getClienteById(int id) {  
		return clienteRepo.findById(id).get();  
	}
	
	
	//saving a specific record by using the method save() of CrudRepository  
	public void saveOrUpdate(Cliente cliente) {  
		clienteRepo.save(cliente);  
	}
	
	//deleting a specific record by using the method deleteById() of CrudRepository  
	public void delete(int id) {  
		clienteRepo.deleteById(id);  
	}
	
	//updating a record  
	public void update(Cliente cliente, int clienteId) {  
		clienteRepo.save(cliente);  
	}  
	
}
