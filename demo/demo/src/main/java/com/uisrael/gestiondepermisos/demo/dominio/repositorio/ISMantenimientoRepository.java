package com.uisrael.gestiondepermisos.demo.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.SMantenimiento;


public interface ISMantenimientoRepository {

    SMantenimiento guardar(SMantenimiento supervisor);

    Optional<SMantenimiento> buscarPorId(int id);

    List<SMantenimiento> listar();

    void eliminar(int id);

}