package com.uisrael.gestiondepermisos.demo.dominio.entidades;

public class Permisos  {

	
   
	public Permisos() {
		super();
	}
	private Integer idPermiso;
    private String nombre;
    private String descripcion;
    private Boolean estado;
	public Integer getIdPermiso() {
		return idPermiso;
	}
	public void setIdPermiso(int idPermiso) {
		this.idPermiso = idPermiso;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Boolean getEstado() {
		return estado;
	}
	public void setEstado(Boolean estado) {
		this.estado = estado;
	}
	@Override
	public String toString() {
		return "PermisosEntity [idPermiso=" + idPermiso + ", nombre=" + nombre + ", descripcion=" + descripcion
				+ ", estado=" + estado + "]";
	}

	
}
