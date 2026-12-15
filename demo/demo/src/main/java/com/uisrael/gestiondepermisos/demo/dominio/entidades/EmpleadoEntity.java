package com.uisrael.gestiondepermisos.demo.dominio.entidades;



public class EmpleadoEntity {

	
	public EmpleadoEntity(int idEmpleado, String nombre, String apellido, String identificacion, String cargo,
			String area, String telefono, String correo, Boolean estado) {
		super();
		
		this.idEmpleado = idEmpleado;
		this.nombre = nombre;
		this.apellido = apellido;
		this.identificacion = identificacion;
		this.cargo = cargo;
		this.area = area;
		this.telefono = telefono;
		this.correo = correo;
		this.estado = estado;
	}
	private int idEmpleado; 
	private String nombre;
    private String apellido;
    private String identificacion;
    private String cargo;
    private String area;
    private String telefono;
    private String correo;
    private Boolean estado;
    
    
	public int getIdEmpleado() {
		return idEmpleado;
	}


	public void setIdEmpleado(int idEmpleado) {
		this.idEmpleado = idEmpleado;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getApellido() {
		return apellido;
	}


	public void setApellido(String apellido) {
		this.apellido = apellido;
	}


	public String getIdentificacion() {
		return identificacion;
	}


	public void setIdentificacion(String identificacion) {
		this.identificacion = identificacion;
	}


	public String getCargo() {
		return cargo;
	}


	public void setCargo(String cargo) {
		this.cargo = cargo;
	}


	public String getArea() {
		return area;
	}


	public void setArea(String area) {
		this.area = area;
	}


	public String getTelefono() {
		return telefono;
	}


	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}


	public String getCorreo() {
		return correo;
	}


	public void setCorreo(String correo) {
		this.correo = correo;
	}


	public Boolean getEstado() {
		return estado;
	}


	public void setEstado(Boolean estado) {
		this.estado = estado;
	}


	@Override
	public String toString() {
		return "EmpleadoEntity [idEmpleado=" + idEmpleado + ", nombre=" + nombre + ", apellido=" + apellido
				+ ", identificacion=" + identificacion + ", cargo=" + cargo + ", area=" + area + ", telefono="
				+ telefono + ", correo=" + correo + ", estado=" + estado + "]";
	}
    
    
	
}
