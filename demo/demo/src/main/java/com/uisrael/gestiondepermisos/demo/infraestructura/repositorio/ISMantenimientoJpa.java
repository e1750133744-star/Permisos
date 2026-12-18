package com.uisrael.gestiondepermisos.demo.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.SMantemientoEntity;

public interface ISMantenimientoJpa extends JpaRepository<SMantemientoEntity, Integer> {

}
