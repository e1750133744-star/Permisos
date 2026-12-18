package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.HSE;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IHSERepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.HSEEntity;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.IHseMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.IHseJpa;

@Repository
public class HseRepositoryImpl implements IHSERepository {

	private final IHseJpa jpaRepositorio;
	private final IHseMapper entityMapper;

	public HseRepositoryImpl(IHseJpa jpaRepositorio, IHseMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public HSE guardar(HSE hse) {

		HSEEntity entity = entityMapper.toEntity(hse);
		HSEEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<HSE> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<HSE> listar() {
		// TODO Auto-generated method stub
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);
	}

}