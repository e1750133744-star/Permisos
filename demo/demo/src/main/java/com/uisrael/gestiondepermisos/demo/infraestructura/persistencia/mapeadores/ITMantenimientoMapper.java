package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.TMantenimiento;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.TMantenimientoEntity;

@Mapper(componentModel = "spring")
public interface ITMantenimientoMapper {

    TMantenimiento toDominio(TMantenimientoEntity entity);

    TMantenimientoEntity toEntity(TMantenimiento tecnico);

}