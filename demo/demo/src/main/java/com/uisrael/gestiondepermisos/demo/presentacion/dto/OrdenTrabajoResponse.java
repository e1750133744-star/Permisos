package com.uisrael.gestiondepermisos.demo.presentacion.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OrdenTrabajoResponse {

	private Integer idOt;
	@NotBlank
	private String codigo;
	private String descripcion;
	private String area;
	private String prioridad;
	private LocalDate fechaProgramada;
	private LocalDate fechaReal;
	private String estado;
	private Integer responsableId;
	private Integer creadorId;
	private LocalDateTime fechaCreacion;
	private String observaciones;

}
