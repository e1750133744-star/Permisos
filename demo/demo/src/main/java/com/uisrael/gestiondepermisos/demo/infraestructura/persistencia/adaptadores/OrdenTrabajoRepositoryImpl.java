package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.OrdenTrabajo;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IOtRepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.IOtMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.IOtJpa;

@Repository
public class OrdenTrabajoRepositoryImpl implements IOtRepository {

    private final IOtJpa jpaRepositorio;
    private final IOtMapper entityMapper;

    public OrdenTrabajoRepositoryImpl(
            IOtJpa jpaRepositorio,
            IOtMapper entityMapper) {
        this.jpaRepositorio = jpaRepositorio;
        this.entityMapper = entityMapper;
    }

	@Override
	public OrdenTrabajo guardar(OrdenTrabajo ordenTrabajo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<OrdenTrabajo> buscarPorId(int id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<OrdenTrabajo> listar() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminar(int id) {
		// TODO Auto-generated method stub
		
	}

  
}