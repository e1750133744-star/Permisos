package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.HSE;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.HSEEntity;

@Mapper(componentModel = "spring")

public interface IHseMapper {

	HSE toDominio (HSEEntity entity);
	HSEEntity toEntity (HSE hse);
	
}
