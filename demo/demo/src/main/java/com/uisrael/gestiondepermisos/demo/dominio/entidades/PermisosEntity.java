package com.uisrael.gestiondepermisos.demo.dominio.entidades;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data

public class PermisosEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
    private int idPermiso;
    private String nombre;
    private String descripcion;
    private Boolean estado;

	
}
