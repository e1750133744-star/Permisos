package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.SMantenimiento;

public interface ISMantenimientoCasoUso {

	SMantenimiento guardar(SMantenimiento supervisor);

	SMantenimiento buscarPorId(int id);

	List<SMantenimiento> listar();

	void eliminar(int id);

}
