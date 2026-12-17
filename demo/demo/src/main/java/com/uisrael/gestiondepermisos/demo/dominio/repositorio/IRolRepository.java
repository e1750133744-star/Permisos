package com.uisrael.gestiondepermisos.demo.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Rol;

public interface IRolRepository {

	 Rol guardar(Rol rol);

	    Optional<Rol> buscarPorId(int id);

	    List<Rol> listar();

	    void eliminar(int id);
}
