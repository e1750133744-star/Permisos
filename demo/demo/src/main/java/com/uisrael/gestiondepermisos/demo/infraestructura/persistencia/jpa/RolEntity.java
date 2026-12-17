package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table (name = "rol")
public class RolEntity implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@Id
	private Integer idRol;
	private String nombre;
	private String descripcion;
	private boolean estado;
	
	
}
