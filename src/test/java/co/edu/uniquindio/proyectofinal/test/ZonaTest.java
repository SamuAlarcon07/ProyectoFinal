package co.edu.uniquindio.proyectofinal.test;

import co.edu.uniquindio.proyectofinal.model.Zona;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ZonaTest {

    @Test
    public void crearZona() {

        Zona zona = new Zona(
                "INF",
                "Zona Infantil",
                300
        );

        assertEquals(
                "Zona Infantil",
                zona.getNombre()
        );
    }
}