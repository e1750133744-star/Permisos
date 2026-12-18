package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Empleado;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IEmpleadoRepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.EmpleadoEntity;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.IEmpleadoMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.IEmpleadoJpa;

public class EmpleadoRepositoryImpl implements IEmpleadoRepository {

	private final IEmpleadoJpa jpaRepositorio;
	private final IEmpleadoMapper entityMapper;

	public EmpleadoRepositoryImpl(IEmpleadoJpa jpaRepositorio, IEmpleadoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Empleado guardar(Empleado empleado) {

		EmpleadoEntity entity = entityMapper.toEntity(empleado);
		EmpleadoEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Empleado> BuscarPorId(int idEmpleado) {

		return jpaRepositorio.findById(idEmpleado).map(entityMapper::toDominio);

	}

	@Override
	public List<Empleado> listarTodos() {

		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int idEmpleado) {
		jpaRepositorio.deleteById(idEmpleado);
	}

}
