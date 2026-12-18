package com.uisrael.gestiondepermisos.demo.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.UsuarioEntity;

public interface IUsuarioJpa extends JpaRepository<UsuarioEntity, Integer> {

}
