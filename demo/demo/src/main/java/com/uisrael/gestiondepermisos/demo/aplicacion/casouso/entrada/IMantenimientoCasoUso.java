package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.TMantenimiento;

public interface IMantenimientoCasoUso {

	TMantenimiento guardar(TMantenimiento tecnico);

	TMantenimiento buscarPorId(int id);

	List<TMantenimiento> listar();

	void eliminar(int id);

}
