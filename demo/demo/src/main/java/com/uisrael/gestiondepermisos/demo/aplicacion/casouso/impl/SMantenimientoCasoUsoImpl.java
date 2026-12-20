package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.impl;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada.ISMantenimientoCasoUso;
import com.uisrael.gestiondepermisos.demo.dominio.entidades.SMantenimiento;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.ISMantenimientoRepository;

public class SMantenimientoCasoUsoImpl implements ISMantenimientoCasoUso {

    private final ISMantenimientoRepository repositorio;

    public SMantenimientoCasoUsoImpl(ISMantenimientoRepository repositorio) {
        this.repositorio = repositorio;
    }

	@Override
	public SMantenimiento guardar(SMantenimiento supervisor) {
        return repositorio.guardar(supervisor);

	}

	@Override
	public SMantenimiento buscarPorId(int id) {
		 return repositorio.buscarPorId(id)
	                .orElseThrow(() -> new RuntimeException("Supervisor de mantenimiento no encontrado"));
	    }

	@Override
	public List<SMantenimiento> listar() {
        return repositorio.listar();

	}

	@Override
	public void eliminar(int id) {
        repositorio.eliminar(id);
	}
}
