package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Empleado;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.EmpleadoEntity;

//POJO se transforma a entity para bd
//Y entity se transforma en POJO para web

@Mapper(componentModel = "spring")
public interface IEmpleadoMapper {

	Empleado toDominio (EmpleadoEntity entity);
	EmpleadoEntity toEntity (Empleado empleado);
	
}
