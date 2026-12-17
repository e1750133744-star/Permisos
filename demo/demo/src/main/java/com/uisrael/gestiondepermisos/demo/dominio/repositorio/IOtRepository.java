package com.uisrael.gestiondepermisos.demo.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.OrdenTrabajo;

public interface IOtRepository {
 
	OrdenTrabajo guardar(OrdenTrabajo ordenTrabajo);

    Optional<OrdenTrabajo> buscarPorId(int id);

    List<OrdenTrabajo> listar();

    void eliminar(int id);


}
