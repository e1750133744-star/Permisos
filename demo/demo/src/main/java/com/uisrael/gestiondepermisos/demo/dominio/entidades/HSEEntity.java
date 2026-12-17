package com.uisrael.gestiondepermisos.demo.dominio.entidades;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class HSEEntity {
	
	
    public HSEEntity(int idDocumento, int ordenId, String tipo, String nombreArchivo, String rutaArchivo,
			LocalDate fechaEmision, LocalDate fechaVencimiento, String estado, String observaciones,
			int registradoPorUsuarioId, int revisadoPorUsuarioId, LocalDateTime fechaRegistro,
			LocalDateTime fechaRevision) {
		super();
		this.idDocumento = idDocumento;
		this.ordenId = ordenId;
		this.tipo = tipo;
		this.nombreArchivo = nombreArchivo;
		this.rutaArchivo = rutaArchivo;
		this.fechaEmision = fechaEmision;
		this.fechaVencimiento = fechaVencimiento;
		this.estado = estado;
		this.observaciones = observaciones;
		this.registradoPorUsuarioId = registradoPorUsuarioId;
		this.revisadoPorUsuarioId = revisadoPorUsuarioId;
		this.fechaRegistro = fechaRegistro;
		this.fechaRevision = fechaRevision;
	}
	private int idDocumento;
    private int ordenId;
    private String tipo;
    private String nombreArchivo;
    private String rutaArchivo;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private String estado;
    private String observaciones;
    private int registradoPorUsuarioId;
    private int revisadoPorUsuarioId;
    private LocalDateTime fechaRegistro;
    private LocalDateTime fechaRevision;
	public int getIdDocumento() {
		return idDocumento;
	}
	public void setIdDocumento(int idDocumento) {
		this.idDocumento = idDocumento;
	}
	public int getOrdenId() {
		return ordenId;
	}
	public void setOrdenId(int ordenId) {
		this.ordenId = ordenId;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getNombreArchivo() {
		return nombreArchivo;
	}
	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}
	public String getRutaArchivo() {
		return rutaArchivo;
	}
	public void setRutaArchivo(String rutaArchivo) {
		this.rutaArchivo = rutaArchivo;
	}
	public LocalDate getFechaEmision() {
		return fechaEmision;
	}
	public void setFechaEmision(LocalDate fechaEmision) {
		this.fechaEmision = fechaEmision;
	}
	public LocalDate getFechaVencimiento() {
		return fechaVencimiento;
	}
	public void setFechaVencimiento(LocalDate fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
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
	public int getRegistradoPorUsuarioId() {
		return registradoPorUsuarioId;
	}
	public void setRegistradoPorUsuarioId(int registradoPorUsuarioId) {
		this.registradoPorUsuarioId = registradoPorUsuarioId;
	}
	public int getRevisadoPorUsuarioId() {
		return revisadoPorUsuarioId;
	}
	public void setRevisadoPorUsuarioId(int revisadoPorUsuarioId) {
		this.revisadoPorUsuarioId = revisadoPorUsuarioId;
	}
	public LocalDateTime getFechaRegistro() {
		return fechaRegistro;
	}
	public void setFechaRegistro(LocalDateTime fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}
	public LocalDateTime getFechaRevision() {
		return fechaRevision;
	}
	public void setFechaRevision(LocalDateTime fechaRevision) {
		this.fechaRevision = fechaRevision;
	}
	@Override
	public String toString() {
		return "HSEEntity [idDocumento=" + idDocumento + ", ordenId=" + ordenId + ", tipo=" + tipo + ", nombreArchivo="
				+ nombreArchivo + ", rutaArchivo=" + rutaArchivo + ", estado=" + estado + ", observaciones="
				+ observaciones + ", registradoPorUsuarioId=" + registradoPorUsuarioId + ", revisadoPorUsuarioId="
				+ revisadoPorUsuarioId + "]";
	}

}
