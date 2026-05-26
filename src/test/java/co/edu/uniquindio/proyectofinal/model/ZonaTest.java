package co.edu.uniquindio.proyectofinal.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ZonaTest {

    @Test
    public void agregarAtraccionTest() {

        Zona zona =
                new Zona("Infantil", 100);

        Atraccion atraccion =
                new Atraccion(
                        "1",
                        "Piscina",
                        TipoAtraccion.ACUATICA,
                        10,
                        1,
                        1,
                        0,
                        false
                );

        zona.agregarAtraccion(atraccion);

        assertEquals(
                1,
                zona.getAtracciones().size()
        );
    }

    @Test
    public void agregarOperadorTest() {

        Zona zona =
                new Zona("Infantil", 100);

        Operador operador =
                new Operador(
                        "Luis",
                        "1",
                        30,
                        "OP1",
                        1000
                );

        zona.agregarOperador(operador);

        assertEquals(
                1,
                zona.getOperadores().size()
        );
    }

    @Test
    public void validarCapacidadZonaTest() {

        Zona zona =
                new Zona("Infantil", 100);

        assertTrue(
                zona.validarCapacidadZona()
        );
    }
}