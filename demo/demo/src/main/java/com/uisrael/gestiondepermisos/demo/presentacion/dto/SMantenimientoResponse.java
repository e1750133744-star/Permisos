package com.uisrael.gestiondepermisos.demo.presentacion.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SMantenimientoResponse {
	
	private Integer idAsignacion;
	private Integer ordenId;
	@NotBlank
	private Integer empleadoId;
	@NotBlank
	private Integer asignadoPorUsuarioId;
	private String rolAsignacion;
	private LocalDate fechaAsignacion;
	private LocalDate fechaFin;
	private String estado;
	private LocalDateTime fechaRegistro;
	private String observaciones;

}
