package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.TMantenimiento;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IMantenimientoRepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.TMantenimientoEntity;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.ITMantenimientoMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.ITMantenimientoJpa;

@Repository
public class TMantenimientoRepositoryImpl implements IMantenimientoRepository {

	private final ITMantenimientoJpa jpaRepositorio;
	private final ITMantenimientoMapper entityMapper;

	public TMantenimientoRepositoryImpl(ITMantenimientoJpa jpaRepositorio, ITMantenimientoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public TMantenimiento guardar(TMantenimiento tecnico) {
		TMantenimientoEntity entity = entityMapper.toEntity(tecnico);
		TMantenimientoEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<TMantenimiento> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<TMantenimiento> listar() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);

	}
}