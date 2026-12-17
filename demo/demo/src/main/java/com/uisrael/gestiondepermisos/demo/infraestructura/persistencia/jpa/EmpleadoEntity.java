package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table (name = "empleado")
public class EmpleadoEntity implements Serializable{	
	
	private static final long serialVersionUID = 1L;
	@Id
	private Integer idEmpleado; 
	private String nombre;
    private String apellido;
    private String identificacion;
    private String cargo;
    private String area;
    private String telefono;
    private String correo;
    private Boolean estado;
}
