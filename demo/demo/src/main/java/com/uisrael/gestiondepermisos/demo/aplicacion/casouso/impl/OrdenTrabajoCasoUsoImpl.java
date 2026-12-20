package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.impl;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada.IOtCasoUso;
import com.uisrael.gestiondepermisos.demo.dominio.entidades.OrdenTrabajo;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IOtRepository;

public class OrdenTrabajoCasoUsoImpl implements IOtCasoUso {

	private final IOtRepository repositorio;

	public OrdenTrabajoCasoUsoImpl(IOtRepository repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public OrdenTrabajo guardar(OrdenTrabajo ordenTrabajo) {
		return repositorio.guardar(ordenTrabajo);
	}

	@Override
	public OrdenTrabajo buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("Orden de trabajo no encontrada"));
	}

	@Override
	public List<OrdenTrabajo> listar() {
		return repositorio.listar();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);

	}

}
