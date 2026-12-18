package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Rol;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IRolRepository;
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
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<Rol> buscarPorId(int id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<Rol> listar() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminar(int id) {
		// TODO Auto-generated method stub
		
	}
}