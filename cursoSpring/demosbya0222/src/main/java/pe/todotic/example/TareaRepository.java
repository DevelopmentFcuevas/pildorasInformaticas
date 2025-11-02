package pe.todotic.example;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin
@Repository
@RepositoryRestResource(path = "tareas", collectionResourceRel = "")
public interface TareaRepository extends JpaRepository<Tarea, Integer> {
	/*
	 * @RepositoryRestResource: Para poder construir nuestra API a partir de 
	 * este repositorio usamos esta anotacion.
	 * path: Indica los endpoints que pueden ser accedidos desde este 
	 * repositorio.
	 * collectionResourceRel: nombre pluralizado que va a tener la coleccion 
	 * de tareas.
	 * 
	 * */

}
