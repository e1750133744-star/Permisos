package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.impl;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada.IRolCasoUso;
import com.uisrael.gestiondepermisos.demo.dominio.entidades.Rol;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IRolRepository;

public class RolCasoUsoImpl implements IRolCasoUso {

	private final IRolRepository repositorio;

	public RolCasoUsoImpl(IRolRepository repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Rol guardar(Rol rol) {
		return repositorio.guardar(rol);

	}

	@Override
	public Rol buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("Rol no encontrado"));
	}

	@Override
	public List<Rol> listar() {
		return repositorio.listar();

	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);

	}

}
