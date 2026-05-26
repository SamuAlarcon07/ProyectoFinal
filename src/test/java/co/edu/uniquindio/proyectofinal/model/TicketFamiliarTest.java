package co.edu.uniquindio.proyectofinal.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TicketFamiliarTest {

    @Test
    public void obtenerTipoTest() {

        TicketFamiliar ticket =
                new TicketFamiliar(
                        "T1",
                        30000,
                        4
                );

        assertEquals(
                "FAMILIAR",
                ticket.obtenerTipo()
        );
    }

    @Test
    public void numeroPersonasTest() {

        TicketFamiliar ticket =
                new TicketFamiliar(
                        "T1",
                        30000,
                        4
                );

        ticket.setNumeroPersonas(5);

        assertEquals(
                5,
                ticket.getNumeroPersonas()
        );
    }
}