package com.uisrael.gestiondepermisos.demo.dominio.entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;


public class OrdenTrabajoEntity {
	
	
	public OrdenTrabajoEntity(int idOt, String codigo, String descripcion, String area, String prioridad,
			LocalDate fechaProgramada, LocalDate fechaReal, String estado, Integer responsableId, Integer creadorId,
			LocalDateTime fechaCreacion, String observaciones) {
		super();
		this.idOt = idOt;
		this.codigo = codigo;
		this.descripcion = descripcion;
		this.area = area;
		this.prioridad = prioridad;
		this.fechaProgramada = fechaProgramada;
		this.fechaReal = fechaReal;
		this.estado = estado;
		this.responsableId = responsableId;
		this.creadorId = creadorId;
		this.fechaCreacion = fechaCreacion;
		this.observaciones = observaciones;
	}
	private int idOt;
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
	public int getIdOt() {
		return idOt;
	}
	public void setIdOt(int idOt) {
		this.idOt = idOt;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public String getPrioridad() {
		return prioridad;
	}
	public void setPrioridad(String prioridad) {
		this.prioridad = prioridad;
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
	public Integer getResponsableId() {
		return responsableId;
	}
	public void setResponsableId(Integer responsableId) {
		this.responsableId = responsableId;
	}
	public Integer getCreadorId() {
		return creadorId;
	}
	public void setCreadorId(Integer creadorId) {
		this.creadorId = creadorId;
	}
	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}
	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	@Override
	public String toString() {
		return "OrdenTrabajoEntity [idOt=" + idOt + ", codigo=" + codigo + ", descripcion=" + descripcion + ", area="
				+ area + ", prioridad=" + prioridad + ", fechaProgramada=" + fechaProgramada + ", fechaReal="
				+ fechaReal + ", estado=" + estado + ", responsableId=" + responsableId + ", creadorId=" + creadorId
				+ ", fechaCreacion=" + fechaCreacion + ", observaciones=" + observaciones + "]";
	}
	
}
