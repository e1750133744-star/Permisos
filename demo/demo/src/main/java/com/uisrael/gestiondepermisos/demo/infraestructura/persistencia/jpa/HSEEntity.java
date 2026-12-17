package com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table (name = "hse")
public class HSEEntity implements Serializable {
	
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
