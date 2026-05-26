package co.edu.uniquindio.proyectofinal.test;

import co.edu.uniquindio.proyectofinal.model.Visitante;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VisitanteTest {

    @Test
    public void pagarSaldoCorrectamente() {

        Visitante visitante = new Visitante(
                "Samuel",
                "123",
                19,
                1.75,
                50000
        );

        boolean resultado = visitante.pagar(10000);

        assertTrue(resultado);

        assertEquals(
                40000,
                visitante.getSaldoVirtual()
        );
    }

    @Test
    public void pagarSinSaldo() {

        Visitante visitante = new Visitante(
                "Laura",
                "111",
                18,
                1.60,
                5000
        );

        boolean resultado = visitante.pagar(10000);

        assertFalse(resultado);
    }
}