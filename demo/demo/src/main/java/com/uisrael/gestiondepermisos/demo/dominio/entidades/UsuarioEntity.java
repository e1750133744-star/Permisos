package com.uisrael.gestiondepermisos.demo.dominio.entidades;

import java.time.LocalDateTime;

public class UsuarioEntity {

	
	public UsuarioEntity() {
		super();
	}
	private int idCliente;
	private String nombre;
    private String apellido;
    private String correo;
    private String password;
    private Integer rolId;
    private Integer empleadoId;
    private Boolean estado;
    private Boolean cambioPassword;
    private LocalDateTime ultimoAcceso;
    private LocalDateTime fechaCreacion;
	public int getIdCliente() {
		return idCliente;
	}
	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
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
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Integer getRolId() {
		return rolId;
	}
	public void setRolId(Integer rolId) {
		this.rolId = rolId;
	}
	public Integer getEmpleadoId() {
		return empleadoId;
	}
	public void setEmpleadoId(Integer empleadoId) {
		this.empleadoId = empleadoId;
	}
	public Boolean getEstado() {
		return estado;
	}
	public void setEstado(Boolean estado) {
		this.estado = estado;
	}
	public Boolean getCambioPassword() {
		return cambioPassword;
	}
	public void setCambioPassword(Boolean cambioPassword) {
		this.cambioPassword = cambioPassword;
	}
	public LocalDateTime getUltimoAcceso() {
		return ultimoAcceso;
	}
	public void setUltimoAcceso(LocalDateTime ultimoAcceso) {
		this.ultimoAcceso = ultimoAcceso;
	}
	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}
	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	@Override
	public String toString() {
		return "UsuarioEntity [idCliente=" + idCliente + ", nombre=" + nombre + ", apellido=" + apellido + ", correo="
				+ correo + ", password=" + password + ", rolId=" + rolId + ", empleadoId=" + empleadoId + ", estado="
				+ estado + ", cambioPassword=" + cambioPassword + "]";
	}
		
}
