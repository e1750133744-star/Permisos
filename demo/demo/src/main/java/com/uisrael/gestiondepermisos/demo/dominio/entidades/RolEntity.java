package com.uisrael.gestiondepermisos.demo.dominio.entidades;


public class RolEntity  {

	public RolEntity(int idRol, String nombre, String descripcion, boolean estado) {
		super();
		this.idRol = idRol;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.estado = estado;
	}
	private int idRol;
	private String nombre;
	private String descripcion;
	private boolean estado;
	public int getIdRol() {
		return idRol;
	}
	public void setIdRol(int idRol) {
		this.idRol = idRol;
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
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	@Override
	public String toString() {
		return "RolEntity [idRol=" + idRol + ", nombre=" + nombre + ", descripcion=" + descripcion + ", estado="
				+ estado + "]";
	}
	
	
}
