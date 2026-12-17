package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table (name = "permisos")
public class PermisosEntity implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@Id
    private Integer idPermiso;
    private String nombre;
    private String descripcion;
    private Boolean estado;

}
