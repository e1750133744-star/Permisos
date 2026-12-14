package com.uisrael.gestiondepermisos.demo;


import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.Empleado;

@SpringBootTest
class DemoApplicationTests {

	@Test
	void prueba() {
 
        Empleado empleado = new Empleado();
        empleado.setIdEmpleado(1);
        empleado.setNombre("Carlos");
        empleado.setApellido("Mendoza");
        empleado.setIdentificacion("1723456789");
        empleado.setCargo("Tecnico de Mantenimiento");
        empleado.setArea("Mantenimiento");
        empleado.setTelefono("0991234567");
        empleado.setCorreo("carlos@womm.com");
        empleado.setEstado(true);

      
        System.out.println("==================================");
        System.out.println("PRUEBA WOMM EJECUTADA");
        System.out.println("Empleado: " + empleado.getNombre());
       }
}


