package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.impl;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada.IHseCasoUso;
import com.uisrael.gestiondepermisos.demo.dominio.entidades.HSE;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IHSERepository;

public class HseCasoUsoImpl implements IHseCasoUso {

	private final IHSERepository repositorio;

	public HseCasoUsoImpl(IHSERepository repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public HSE guardar(HSE hse) {
		// TODO Auto-generated method stub
		return repositorio.guardar(hse);
	}

	@Override
	public HSE buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("HSE no encontrado"));
	}

	@Override
	public List<HSE> listar() {
		return repositorio.listar();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);

	}

}