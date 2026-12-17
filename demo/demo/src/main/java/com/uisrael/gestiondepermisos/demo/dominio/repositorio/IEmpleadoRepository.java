package com.uisrael.gestiondepermisos.demo.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Empleado;

public interface IEmpleadoRepository {

	Empleado guardar (Empleado empleado);
	Optional<Empleado> BuscarPorId(int idEmpleado);
	List<Empleado> listarTodos();
	void eliminar (int idEmpleado);
	
}
