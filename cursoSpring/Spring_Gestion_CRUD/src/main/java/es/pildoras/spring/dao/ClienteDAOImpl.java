package es.pildoras.spring.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import es.pildoras.spring.entitys.Cliente;

@Repository
public class ClienteDAOImpl implements ClienteDAO {
	
	@Autowired
	private SessionFactory sessionFactory;

	@Override
	@Transactional
	public List<Cliente> getClientes() {
		//Obtener la session
		Session miSession = sessionFactory.getCurrentSession();
		
		//Crear la consulta(Query)
		Query<Cliente> miQuery = miSession.createQuery("from cliente", Cliente.class);
		
		//ejecutar la query y devolver resultados
		List<Cliente> clientes = miQuery.getResultList();
		
		return clientes;
	}

}
