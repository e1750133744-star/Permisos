package com.uisrael.gestiondepermisos.demo.presentacion.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UsuarioRequest {

	private Integer idCliente;
	@NotBlank
	private String nombre;
	@NotBlank
	private String apellido;
	private String correo;
	@NotBlank
	private String password;
	private Integer rolId;
	private Integer empleadoId;
	private Boolean estado;
	private Boolean cambioPassword;
	private LocalDateTime ultimoAcceso;
	private LocalDateTime fechaCreacion;

}
