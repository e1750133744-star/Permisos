package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Empleado;

public interface IEmpleadoCasoUso {
	
	Empleado guardar (Empleado empleado);
	Empleado buscarPorId(int idEmpleado);
	List<Empleado> listarTodos();
	void eliminar (int idEmpleado);
}
