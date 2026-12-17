package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.OrdenTrabajo;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.OrdenTrabajoEntity;

@Mapper(componentModel = "spring")

public interface IOtMapper {
	
	OrdenTrabajo toDominio (OrdenTrabajoEntity entity);
	OrdenTrabajoEntity toENEntity (OrdenTrabajo ot);

}
