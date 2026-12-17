package com.uisrael.gestiondepermisos.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import com.uisrael.gestiondepermisos.demo.infraestructura.persistencia.jpa.EmpleadoEntity;

@SpringBootTest
class DemoApplicationTests {

	@Test
	void prueba() {
 
        EmpleadoEntity empleadoEntity = new EmpleadoEntity();
        empleadoEntity.setIdEmpleado(1);
        empleadoEntity.setNombre("Carlos");
        empleadoEntity.setApellido("Mendoza");
        empleadoEntity.setIdentificacion("1723456789");
        empleadoEntity.setCargo("Tecnico de Mantenimiento");
        empleadoEntity.setArea("Mantenimiento");
        empleadoEntity.setTelefono("0991234567");
        empleadoEntity.setCorreo("carlos@womm.com");
        empleadoEntity.setEstado(true);

      
        System.out.println("==================================");
        System.out.println("PRUEBA WOMM EJECUTADA");
        System.out.println("Empleado: " + empleadoEntity.getNombre());
       }
}


