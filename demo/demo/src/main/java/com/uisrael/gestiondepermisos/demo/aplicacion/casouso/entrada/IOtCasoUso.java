package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.OrdenTrabajo;

public interface IOtCasoUso {

	OrdenTrabajo guardar(OrdenTrabajo ordenTrabajo);

	OrdenTrabajo buscarPorId(int id);

	List<OrdenTrabajo> listar();

	void eliminar(int id);

}
