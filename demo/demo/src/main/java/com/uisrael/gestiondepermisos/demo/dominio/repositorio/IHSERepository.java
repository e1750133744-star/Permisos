package com.uisrael.gestiondepermisos.demo.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.HSE;


public interface IHSERepository {

	   HSE guardar(HSE hse);

	    Optional<HSE> buscarPorId(int id);

	    List<HSE> listar();

	    void eliminar(int id);

}
