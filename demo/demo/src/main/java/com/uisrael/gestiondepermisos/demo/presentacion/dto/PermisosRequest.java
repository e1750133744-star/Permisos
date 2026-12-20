package com.uisrael.gestiondepermisos.demo.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PermisosRequest {

	private Integer idPermiso;
	@NotBlank
	private String nombre;
	private String descripcion;
	private Boolean estado;
	
}
