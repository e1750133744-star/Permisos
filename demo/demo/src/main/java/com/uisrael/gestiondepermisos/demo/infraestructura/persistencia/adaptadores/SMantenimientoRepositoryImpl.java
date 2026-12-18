package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.SMantenimiento;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.ISMantenimientoRepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.SMantemientoEntity;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.ISMantenimientoMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.ISMantenimientoJpa;

@Repository
public class SMantenimientoRepositoryImpl implements ISMantenimientoRepository {

	private final ISMantenimientoJpa jpaRepositorio;
	private final ISMantenimientoMapper entityMapper;

	public SMantenimientoRepositoryImpl(ISMantenimientoJpa jpaRepositorio, ISMantenimientoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public SMantenimiento guardar(SMantenimiento supervisor) {

		SMantemientoEntity entity = entityMapper.toEntity(supervisor);
		SMantemientoEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<SMantenimiento> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<SMantenimiento> listar() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);

	}
}