package co.edu.uniquindio.proyectofinal.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VisitanteTest {

    @Test
    public void pagarCorrectamenteTest() {

        Visitante visitante =
                new Visitante(
                        "Juan",
                        "1",
                        20,
                        1.80,
                        10000
                );

        assertTrue(
                visitante.pagar(5000)
        );
    }

    @Test
    public void pagarSinSaldoTest() {

        Visitante visitante =
                new Visitante(
                        "Juan",
                        "1",
                        20,
                        1.80,
                        1000
                );

        assertFalse(
                visitante.pagar(5000)
        );
    }

    @Test
    public void agregarFavoritaTest() {

        Visitante visitante =
                new Visitante(
                        "Juan",
                        "1",
                        20,
                        1.80,
                        10000
                );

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

        visitante.agregarFavorita(atraccion);

        assertEquals(
                1,
                visitante.getFavoritas().size()
        );
    }
}