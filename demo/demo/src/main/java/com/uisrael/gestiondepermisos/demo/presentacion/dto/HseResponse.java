package com.uisrael.gestiondepermisos.demo.presentacion.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class HseResponse {

	private Integer idDocumento;
	@NotBlank
	private Integer ordenId;
	private String tipo;
	private String nombreArchivo;
	private String rutaArchivo;
	private LocalDate fechaEmision;
	private LocalDate fechaVencimiento;
	private String estado;
	private String observaciones;
	private Integer registradoPorUsuarioId;
	private Integer revisadoPorUsuarioId;
	private LocalDateTime fechaRegistro;
	private LocalDateTime fechaRevision;

}
