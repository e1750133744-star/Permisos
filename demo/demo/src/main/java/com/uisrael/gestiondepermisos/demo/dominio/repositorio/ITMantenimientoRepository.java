package com.uisrael.gestiondepermisos.demo.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.TMantenimiento;

public interface ITMantenimientoRepository {

	TMantenimiento guardar(TMantenimiento supervisor);

	Optional<TMantenimiento> buscarPorId(int id);

	List<TMantenimiento> listar();

	void eliminar(int id);
}
