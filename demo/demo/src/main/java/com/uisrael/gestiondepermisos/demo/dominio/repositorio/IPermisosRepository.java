package com.uisrael.gestiondepermisos.demo.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Permisos;


public interface IPermisosRepository {

	  Permisos guardar(Permisos permisos);

	    Optional<Permisos> buscarPorId(int id);

	    List<Permisos> listar();

	    void eliminar(int id);
}
