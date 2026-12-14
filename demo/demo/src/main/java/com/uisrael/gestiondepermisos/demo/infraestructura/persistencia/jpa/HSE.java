package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data

public class HSE implements Serializable {
	
	private static final long serialVersionUID = 1L;
	@Id
    private int idDocumento;
    private int ordenId;
    private String tipo;
    private String nombreArchivo;
    private String rutaArchivo;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private String estado;
    private String observaciones;
    private int registradoPorUsuarioId;
    private int revisadoPorUsuarioId;
    private LocalDateTime fechaRegistro;
    private LocalDateTime fechaRevision;

}
