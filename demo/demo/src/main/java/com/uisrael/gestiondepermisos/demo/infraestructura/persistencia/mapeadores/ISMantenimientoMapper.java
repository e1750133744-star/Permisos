package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.SMantenimiento;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.SMantemientoEntity;

@Mapper(componentModel = "spring")
public interface ISMantenimientoMapper {

    SMantenimiento toDominio(SMantemientoEntity entity);

    SMantemientoEntity toEntity(SMantenimiento supervisor);

}