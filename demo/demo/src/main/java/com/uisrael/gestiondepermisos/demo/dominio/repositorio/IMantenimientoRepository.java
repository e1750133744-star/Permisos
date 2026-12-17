package com.uisrael.gestiondepermisos.demo.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.TMantenimiento;

public interface IMantenimientoRepository {

    TMantenimiento guardar(TMantenimiento tecnico);

    Optional<TMantenimiento> buscarPorId(int id);

    List<TMantenimiento> listar();

    void eliminar(int id);

}