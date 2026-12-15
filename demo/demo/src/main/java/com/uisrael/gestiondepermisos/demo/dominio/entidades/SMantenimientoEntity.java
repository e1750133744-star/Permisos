package com.uisrael.gestiondepermisos.demo.dominio.entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;


public class SMantenimientoEntity {


	public SMantenimientoEntity(int idAsignacion, int ordenId, int empleadoId, int asignadoPorUsuarioId,
			String rolAsignacion, LocalDate fechaAsignacion, LocalDate fechaFin, String estado,
			LocalDateTime fechaRegistro, String observaciones) {
		super();
		this.idAsignacion = idAsignacion;
		this.ordenId = ordenId;
		this.empleadoId = empleadoId;
		this.asignadoPorUsuarioId = asignadoPorUsuarioId;
		this.rolAsignacion = rolAsignacion;
		this.fechaAsignacion = fechaAsignacion;
		this.fechaFin = fechaFin;
		this.estado = estado;
		this.fechaRegistro = fechaRegistro;
		this.observaciones = observaciones;
	}
	private int idAsignacion;
	private int ordenId;
	private int empleadoId;
	private int asignadoPorUsuarioId;
	private String rolAsignacion;
	private LocalDate fechaAsignacion;
	private LocalDate fechaFin;
	private String estado;
	private LocalDateTime fechaRegistro;
	private String observaciones;
	public int getIdAsignacion() {
		return idAsignacion;
	}
	public void setIdAsignacion(int idAsignacion) {
		this.idAsignacion = idAsignacion;
	}
	public int getOrdenId() {
		return ordenId;
	}
	public void setOrdenId(int ordenId) {
		this.ordenId = ordenId;
	}
	public int getEmpleadoId() {
		return empleadoId;
	}
	public void setEmpleadoId(int empleadoId) {
		this.empleadoId = empleadoId;
	}
	public int getAsignadoPorUsuarioId() {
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
