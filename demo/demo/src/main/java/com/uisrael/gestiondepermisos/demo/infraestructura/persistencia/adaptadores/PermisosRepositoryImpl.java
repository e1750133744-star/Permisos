package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Permisos;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IPermisosRepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.IPermisosMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.IPermisosJpa;

@Repository
public class PermisosRepositoryImpl implements IPermisosRepository {

    private final IPermisosJpa jpaRepositorio;
    private final IPermisosMapper entityMapper;

    public PermisosRepositoryImpl(
            IPermisosJpa jpaRepositorio,
            IPermisosMapper entityMapper) {
        this.jpaRepositorio = jpaRepositorio;
        this.entityMapper = entityMapper;
    }

	@Override
	public Permisos guardar(Permisos permisos) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<Permisos> buscarPorId(int id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<Permisos> listar() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminar(int id) {
		// TODO Auto-generated method stub
		
	}

}