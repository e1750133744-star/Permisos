package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Rol;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.RolEntity;

@Mapper(componentModel = "spring")
public interface IRolMapper {

    Rol toDominio(RolEntity entity);

    RolEntity toEntity(Rol rol);

}