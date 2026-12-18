package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Permisos;

public interface IPermisosCasoUso {

	Permisos guardar(Permisos permisos);

	Permisos buscarPorId(int id);

	List<Permisos> listar();

	void eliminar(int id);

}
