package com.uisrael.gestiondepermisos.demo.presentacion.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TMantenimientoResponse {
	
	private Integer idActividad;
	private Integer ordenId;
	@NotBlank
	private Integer empleadoResponsableId;
	@NotBlank
	private String descripcion;
	private LocalDate fechaProgramada;
	private LocalDate fechaReal;
	private String estado;
	private String observaciones;
	private String registradoPorUsuarioId;
	private String actualizadoPorUsuarioId;
	private LocalDateTime fechaRegistro;
	private LocalDateTime fechaActualizacion;

}
