package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.TMantenimiento;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IMantenimientoRepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.ITMantenimientoMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.ITMantenimientoJpa;

@Repository
public class TMantenimientoRepositoryImpl implements IMantenimientoRepository {

    private final ITMantenimientoJpa jpaRepositorio;
    private final ITMantenimientoMapper entityMapper;

    public TMantenimientoRepositoryImpl(
            ITMantenimientoJpa jpaRepositorio,
            ITMantenimientoMapper entityMapper) {
        this.jpaRepositorio = jpaRepositorio;
        this.entityMapper = entityMapper;
    }

	@Override
	public TMantenimiento guardar(TMantenimiento tecnico) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<TMantenimiento> buscarPorId(int id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<TMantenimiento> listar() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminar(int id) {
		// TODO Auto-generated method stub
		
	}
}