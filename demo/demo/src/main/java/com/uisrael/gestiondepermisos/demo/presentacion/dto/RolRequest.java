package com.uisrael.gestiondepermisos.demo.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RolRequest {

	private Integer idRol;
	private String nombre;
	@NotBlank
	private String descripcion;
	private boolean estado;
	
}
