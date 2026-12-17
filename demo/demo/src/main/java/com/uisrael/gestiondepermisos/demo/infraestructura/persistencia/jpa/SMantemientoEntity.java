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
@Table (name = "s_mantenimiento")
public class SMantemientoEntity implements Serializable{

	private static final long serialVersionUID = 1L;
	@Id

	private Integer idAsignacion;
	private Integer ordenId;
	private Integer empleadoId;
	private Integer asignadoPorUsuarioId;
	private String rolAsignacion;
	private LocalDate fechaAsignacion;
	private LocalDate fechaFin;
	private String estado;
	private LocalDateTime fechaRegistro;
	private String observaciones;

}
