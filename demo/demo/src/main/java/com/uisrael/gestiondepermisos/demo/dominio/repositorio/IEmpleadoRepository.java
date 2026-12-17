package com.uisrael.gestiondepermisos.demo.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.EmpleadoEntity;

public interface IEmpleadoRepository {

	EmpleadoEntity guardar (EmpleadoEntity empleado);
	Optional<EmpleadoEntity> BuscarPorId(int idEmpleado);
	List<EmpleadoEntity> listarTodos();
	void eliminar (int idEmpleado);
	
}
