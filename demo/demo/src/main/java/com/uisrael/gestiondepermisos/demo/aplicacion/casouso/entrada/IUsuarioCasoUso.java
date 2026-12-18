package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Usuario;

public interface IUsuarioCasoUso {

	Usuario guardar(Usuario usuario);

	Usuario buscarPorId(int id);

	List<Usuario> listar();

	void eliminar(int id);
}
