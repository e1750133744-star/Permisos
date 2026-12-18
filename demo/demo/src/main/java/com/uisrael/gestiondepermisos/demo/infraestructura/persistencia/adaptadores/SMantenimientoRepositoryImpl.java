package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.SMantenimiento;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.ISMantenimientoRepository;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores.ISMantenimientoMapper;
import com.uisrael.gestiondepermisos.demo.infraestructura.repositorio.ISMantenimientoJpa;

@Repository
public class SMantenimientoRepositoryImpl implements ISMantenimientoRepository {

    private final ISMantenimientoJpa jpaRepositorio;
    private final ISMantenimientoMapper entityMapper;

    public SMantenimientoRepositoryImpl(
            ISMantenimientoJpa jpaRepositorio,
            ISMantenimientoMapper entityMapper) {
        this.jpaRepositorio = jpaRepositorio;
        this.entityMapper = entityMapper;
    }

	@Override
	public SMantenimiento guardar(SMantenimiento supervisor) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<SMantenimiento> buscarPorId(int id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<SMantenimiento> listar() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void eliminar(int id) {
		// TODO Auto-generated method stub
		
	}
}