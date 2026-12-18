package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.OrdenTrabajo;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IOtRepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.OrdenTrabajoEntity;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.IOtMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.IOtJpa;

@Repository
public class OrdenTrabajoRepositoryImpl implements IOtRepository {

	private final IOtJpa jpaRepositorio;
	private final IOtMapper entityMapper;

	public OrdenTrabajoRepositoryImpl(IOtJpa jpaRepositorio, IOtMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public OrdenTrabajo guardar(OrdenTrabajo ordenTrabajo) {

		OrdenTrabajoEntity entity = entityMapper.toEntity(ordenTrabajo);
		OrdenTrabajoEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<OrdenTrabajo> buscarPorId(int id) {
		// TODO Auto-generated method stub
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<OrdenTrabajo> listar() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);

	}

}