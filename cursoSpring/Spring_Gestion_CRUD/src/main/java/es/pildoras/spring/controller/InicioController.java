package es.pildoras.spring.controller;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import es.pildoras.spring.dao.ClienteDAO;
import es.pildoras.spring.entitys.Cliente;
import es.pildoras.spring.service.ClienteServiceImpl;

@Controller
@RequestMapping("/cliente")
public class InicioController {
	
	//private ClienteDAO clienteDAO;
	
	@Autowired
	private ClienteServiceImpl clienteServiceImpl;
	
	@RequestMapping("/lista")
	public String listaClientes(Model model) {
		
		//obtener los clientes desde el DAO
		//List<Cliente> listaClientes = clienteDAO.getClientes();//
		List<Cliente> listaClientes = clienteServiceImpl.getAllClientes();
		
		
		//agregar los clientes al modelo
		model.addAttribute("clientes", listaClientes);
		
		return "lista-clientes";
	}
	
	
	@RequestMapping("/muestraFormularioAgregar")
	public String muestraFormularioAgregar(Model model) {
		
		Cliente cliente = new Cliente();
		
		//agregar cliente al model
		model.addAttribute("cliente", cliente);
		
		return "muestraFormularioAgregar";
	}
	
	
	@PostMapping("/insertarCliente")
	@Transactional
	public String insertarCliente(@ModelAttribute("cliente") Cliente cliente) {
		
		//insertar cliente en la BBDD
		clienteServiceImpl.saveOrUpdate(cliente);
		
		return "redirect:/cliente/lista";
	}
	
	
	@GetMapping("/muestraFormularioActualizar/{id}")
	public String muestraFormularioActualizar(@RequestParam("id") int id, Model model) {
		System.out.println("AAA "+id);
		//obtener el cliente
		Cliente cliente = clienteServiceImpl.getClienteById(id);
		
		//establecer el cliente como atributo del modelo
		model.addAttribute("cliente", cliente);
		
		//enviar al formulario
		return "formularioCliente";
	}
	
}
