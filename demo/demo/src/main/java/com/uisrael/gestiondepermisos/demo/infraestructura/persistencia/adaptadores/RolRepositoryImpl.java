package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Rol;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IRolRepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.RolEntity;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.IRolMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.IRolJpa;

@Repository
public class RolRepositoryImpl implements IRolRepository {

	private final IRolJpa jpaRepositorio;
	private final IRolMapper entityMapper;

	public RolRepositoryImpl(IRolJpa jpaRepositorio, IRolMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Rol guardar(Rol rol) {

		RolEntity entity = entityMapper.toEntity(rol);
		RolEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Rol> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<Rol> listar() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);

	}
}