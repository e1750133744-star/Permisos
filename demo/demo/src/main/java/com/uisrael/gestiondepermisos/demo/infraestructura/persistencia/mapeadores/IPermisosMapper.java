package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Permisos;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.PermisosEntity;

@Mapper(componentModel = "spring")
public interface IPermisosMapper {

    Permisos toDominio(PermisosEntity entity);

    PermisosEntity toEntity(Permisos permisos);

}