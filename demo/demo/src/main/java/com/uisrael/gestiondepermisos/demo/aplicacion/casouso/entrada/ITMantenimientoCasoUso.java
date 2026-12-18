package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.TMantenimiento;

public interface ITMantenimientoCasoUso {

	TMantenimiento guardar(TMantenimiento supervisor);

	TMantenimiento buscarPorId(int id);

	List<TMantenimiento> listar();

	void eliminar(int id);

}
