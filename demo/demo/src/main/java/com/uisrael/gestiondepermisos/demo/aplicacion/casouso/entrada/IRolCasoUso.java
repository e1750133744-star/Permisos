package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Rol;

public interface IRolCasoUso {

	Rol guardar(Rol rol);

	Rol buscarPorId(int id);

	List<Rol> listar();

	void eliminar(int id);

}
