package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Usuario;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.UsuarioEntity;

@Mapper(componentModel = "spring")
public interface IUsuarioMapper {

    Usuario toDominio(UsuarioEntity entity);

    UsuarioEntity toEntity(Usuario usuario);

}