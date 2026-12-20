package com.uisrael.gestiondepermisos.demo.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmpleadoRequestDTO {

	private int idEmpleado;
	@NotBlank
	private String nombre;
	private String apellido;
	private String identificacion;
	private String cargo;
	private String area;
	private String telefono;
	private String correo;
	private Boolean estado;

}
