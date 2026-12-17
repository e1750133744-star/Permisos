package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table (name = "usuario")
public class UsuarioEntity implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@Id
	private Integer idCliente;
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
	
}
