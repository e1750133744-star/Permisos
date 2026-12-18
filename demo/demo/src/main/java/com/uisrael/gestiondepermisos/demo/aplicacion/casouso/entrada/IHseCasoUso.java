package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.HSE;

public interface IHseCasoUso {

	HSE guardar(HSE hse);

	HSE buscarPorId(int id);

	List<HSE> listar();

	void eliminar(int id);
}
