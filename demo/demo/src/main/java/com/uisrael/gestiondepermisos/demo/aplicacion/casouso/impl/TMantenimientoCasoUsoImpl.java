package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.impl;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada.ITMantenimientoCasoUso;
import com.uisrael.gestiondepermisos.demo.dominio.entidades.TMantenimiento;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.ITMantenimientoRepository;

public class TMantenimientoCasoUsoImpl implements ITMantenimientoCasoUso {

	private final ITMantenimientoRepository repositorio;

	public TMantenimientoCasoUsoImpl(ITMantenimientoRepository repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public TMantenimiento guardar(TMantenimiento tecnico) {
		return repositorio.guardar(tecnico);

	}

	@Override
	public TMantenimiento buscarPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RuntimeException("Técnico de mantenimiento no encontrado"));
	}

	@Override
	public List<TMantenimiento> listar() {
		return repositorio.listar();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);

	}
}
