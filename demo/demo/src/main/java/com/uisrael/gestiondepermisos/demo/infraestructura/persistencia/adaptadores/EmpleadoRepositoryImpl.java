package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Empleado;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IEmpleadoRepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.IEmpleadoMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.IEmpleadoJpa;

public class EmpleadoRepositoryImpl implements IEmpleadoRepository{

	private final IEmpleadoJpa jpaRepositorio;
	private final IEmpleadoMapper entityMapper;
	
	public EmpleadoRepositoryImpl(IEmpleadoJpa jpaRepositorio, IEmpleadoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Empleado guardar(Empleado empleado) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<Empleado> BuscarPorId(int idEmpleado) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<Empleado> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminar(int idEmpleado) {
		// TODO Auto-generated method stub
		
	}

}
