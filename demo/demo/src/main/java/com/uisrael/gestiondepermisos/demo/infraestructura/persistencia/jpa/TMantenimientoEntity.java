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
@Table (name = "t_mantenimiento")
public class TMantenimientoEntity implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@Id
	
	private Integer idActividad;
    private Integer ordenId;
    private Integer empleadoResponsableId;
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
