package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.impl;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada.IEmpleadoCasoUso;
import com.uisrael.gestiondepermisos.demo.dominio.entidades.Empleado;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IEmpleadoRepository;

public class EmpleadoCasoUsoImpl implements IEmpleadoCasoUso {

	private final IEmpleadoRepository repositorio;

	public EmpleadoCasoUsoImpl(IEmpleadoRepository repositorio) {

		this.repositorio = repositorio;
	}

	@Override
	public Empleado guardar(Empleado empleado) {
		return repositorio.guardar(empleado);
	}

	@Override
	public Empleado buscarPorId(int idEmpleado) {
		return repositorio.BuscarPorId(idEmpleado).orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
	}

	@Override
	public List<Empleado> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int idEmpleado) {
		repositorio.eliminar(idEmpleado);
	}

}
