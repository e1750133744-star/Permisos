package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data

public class Empleado implements Serializable{	
	
	private static final long serialVersionUID = 1L;
	@Id
	private int idEmpleado; 
	private String nombre;
    private String apellido;
    private String identificacion;
    private String cargo;
    private String area;
    private String telefono;
    private String correo;
    private Boolean estado;
}
