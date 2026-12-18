package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Usuario;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IUsuarioRepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.IUsuarioMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.IUsuarioJpa;

@Repository
public class UsuarioRepositoryImpl implements IUsuarioRepository {

    private final IUsuarioJpa jpaRepositorio;
    private final IUsuarioMapper entityMapper;

    public UsuarioRepositoryImpl(
            IUsuarioJpa jpaRepositorio,
            IUsuarioMapper entityMapper) {
        this.jpaRepositorio = jpaRepositorio;
        this.entityMapper = entityMapper;
    }

	@Override
	public Usuario guardar(Usuario usuario) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<Usuario> buscarPorId(int id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<Usuario> listar() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminar(int id) {
		// TODO Auto-generated method stub
		
	}
}