package com.uisrael.gestiondepermisos.demo.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.TMantenimiento;

public interface ITMantenimientoJpa extends JpaRepository<TMantenimiento, Integer>{

}
