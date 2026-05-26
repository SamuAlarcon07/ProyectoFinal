package co.edu.uniquindio.proyectofinal.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AdministradorTest {

    @Test
    public void crearAdministradorTest() {

        Administrador administrador =
                new Administrador(
                        "Carlos",
                        "123",
                        40,
                        "EMP1",
                        2000000
                );

        assertEquals("Carlos", administrador.getNombre());
        assertEquals("123", administrador.getDocumento());
        assertEquals(40, administrador.getEdad());
        assertEquals("EMP1", administrador.getIdEmpleado());
        assertEquals(3000000, administrador.getSueldo());
    }
}