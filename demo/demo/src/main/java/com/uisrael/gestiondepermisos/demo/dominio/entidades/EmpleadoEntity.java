package com.uisrael.gestiondepermisos.demo.dominio.entidades;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data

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
	@Override
	public String toString() {
		return "EmpleadoEntity [idEmpleado=" + idEmpleado + ", nombre=" + nombre + ", apellido=" + apellido
				+ ", identificacion=" + identificacion + ", cargo=" + cargo + ", area=" + area + ", telefono="
				+ telefono + ", correo=" + correo + ", estado=" + estado + "]";
	}
    
    
	
}
