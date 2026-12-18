package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Permisos;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IPermisosRepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.PermisosEntity;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.IPermisosMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.IPermisosJpa;

@Repository
public class PermisosRepositoryImpl implements IPermisosRepository {

	private final IPermisosJpa jpaRepositorio;
	private final IPermisosMapper entityMapper;

	public PermisosRepositoryImpl(IPermisosJpa jpaRepositorio, IPermisosMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Permisos guardar(Permisos permisos) {

		PermisosEntity entity = entityMapper.toEntity(permisos);
		PermisosEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Permisos> buscarPorId(int id) {

		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<Permisos> listar() {
		// TODO Auto-generated method stub
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);

	}

}