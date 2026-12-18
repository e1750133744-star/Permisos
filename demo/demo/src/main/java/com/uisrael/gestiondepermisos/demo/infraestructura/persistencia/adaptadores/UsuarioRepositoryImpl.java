package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Usuario;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IUsuarioRepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.UsuarioEntity;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.IUsuarioMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.IUsuarioJpa;

@Repository
public class UsuarioRepositoryImpl implements IUsuarioRepository {

	private final IUsuarioJpa jpaRepositorio;
	private final IUsuarioMapper entityMapper;

	public UsuarioRepositoryImpl(IUsuarioJpa jpaRepositorio, IUsuarioMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Usuario guardar(Usuario usuario) {

		UsuarioEntity entity = entityMapper.toEntity(usuario);
		UsuarioEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);

	}

	@Override
	public Optional<Usuario> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<Usuario> listar() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);

	}
}