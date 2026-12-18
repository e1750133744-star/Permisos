package com.uisrael.gestiondepermisos.demo.dominio.entidades;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class SMantenimiento {

	public SMantenimiento() {
		super();
	}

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

	public Integer getIdAsignacion() {
		return idAsignacion;
	}

	public void setIdAsignacion(int idAsignacion) {
		this.idAsignacion = idAsignacion;
	}

	public Integer getOrdenId() {
		return ordenId;
	}

	public void setOrdenId(int ordenId) {
		this.ordenId = ordenId;
	}

	public Integer getEmpleadoId() {
		return empleadoId;
	}

	public void setEmpleadoId(int empleadoId) {
		this.empleadoId = empleadoId;
	}

	public Integer getAsignadoPorUsuarioId() {
		return asignadoPorUsuarioId;
	}

	public void setAsignadoPorUsuarioId(int asignadoPorUsuarioId) {
		this.asignadoPorUsuarioId = asignadoPorUsuarioId;
	}

	public String getRolAsignacion() {
		return rolAsignacion;
	}

	public void setRolAsignacion(String rolAsignacion) {
		this.rolAsignacion = rolAsignacion;
	}

	public LocalDate getFechaAsignacion() {
		return fechaAsignacion;
	}

	public void setFechaAsignacion(LocalDate fechaAsignacion) {
		this.fechaAsignacion = fechaAsignacion;
	}

	public LocalDate getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public LocalDateTime getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDateTime fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	@Override
	public String toString() {
		return "SMantenimientoEntity [idAsignacion=" + idAsignacion + ", ordenId=" + ordenId + ", empleadoId="
				+ empleadoId + ", asignadoPorUsuarioId=" + asignadoPorUsuarioId + ", rolAsignacion=" + rolAsignacion
				+ ", fechaAsignacion=" + fechaAsignacion + ", fechaFin=" + fechaFin + ", estado=" + estado
				+ ", fechaRegistro=" + fechaRegistro + ", observaciones=" + observaciones + "]";
	}

}
