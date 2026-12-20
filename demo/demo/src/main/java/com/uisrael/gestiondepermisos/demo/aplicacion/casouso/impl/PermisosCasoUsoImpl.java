package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.impl;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada.IPermisosCasoUso;
import com.uisrael.gestiondepermisos.demo.dominio.entidades.Permisos;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IPermisosRepository;

public class PermisosCasoUsoImpl implements IPermisosCasoUso {

	private final IPermisosRepository repositorio;

	public PermisosCasoUsoImpl(IPermisosRepository repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Permisos guardar(Permisos permisos) {
		return repositorio.guardar(permisos);
	}

	@Override
	public Permisos buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("Permiso no encontrado"));
	}

	@Override
	public List<Permisos> listar() {
		return repositorio.listar();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);

	}
}
