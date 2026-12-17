package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table (name = "orden_trabajo")
public class OrdenTrabajoEntity implements Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private Integer idOt;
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
