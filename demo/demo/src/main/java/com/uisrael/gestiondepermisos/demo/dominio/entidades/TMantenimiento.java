package com.uisrael.gestiondepermisos.demo.dominio.entidades;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TMantenimiento {

	
	
	public TMantenimiento() {
		super();
	}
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
	public Integer getIdActividad() {
		return idActividad;
	}
	public void setIdActividad(int idActividad) {
		this.idActividad = idActividad;
	}
	public Integer getOrdenId() {
		return ordenId;
	}
	public void setOrdenId(int ordenId) {
		this.ordenId = ordenId;
	}
	public Integer getEmpleadoResponsableId() {
		return empleadoResponsableId;
	}
	public void setEmpleadoResponsableId(int empleadoResponsableId) {
		this.empleadoResponsableId = empleadoResponsableId;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public LocalDate getFechaProgramada() {
		return fechaProgramada;
	}
	public void setFechaProgramada(LocalDate fechaProgramada) {
		this.fechaProgramada = fechaProgramada;
	}
	public LocalDate getFechaReal() {
		return fechaReal;
	}
	public void setFechaReal(LocalDate fechaReal) {
		this.fechaReal = fechaReal;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	public String getRegistradoPorUsuarioId() {
		return registradoPorUsuarioId;
	}
	public void setRegistradoPorUsuarioId(String registradoPorUsuarioId) {
		this.registradoPorUsuarioId = registradoPorUsuarioId;
	}
	public String getActualizadoPorUsuarioId() {
		return actualizadoPorUsuarioId;
	}
	public void setActualizadoPorUsuarioId(String actualizadoPorUsuarioId) {
		this.actualizadoPorUsuarioId = actualizadoPorUsuarioId;
	}
	public LocalDateTime getFechaRegistro() {
		return fechaRegistro;
	}
	public void setFechaRegistro(LocalDateTime fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}
	public LocalDateTime getFechaActualizacion() {
		return fechaActualizacion;
	}
	public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
		this.fechaActualizacion = fechaActualizacion;
	}
	@Override
	public String toString() {
		return "TMantenimientoEntity [idActividad=" + idActividad + ", ordenId=" + ordenId + ", empleadoResponsableId="
				+ empleadoResponsableId + ", descripcion=" + descripcion + ", estado=" + estado + ", observaciones="
				+ observaciones + ", registradoPorUsuarioId=" + registradoPorUsuarioId + ", actualizadoPorUsuarioId="
				+ actualizadoPorUsuarioId + "]";
	}

	
}
