package co.edu.uniquindio.proyectofinal.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TicketFastPassTest {

    @Test
    public void obtenerTipoTest() {

        TicketFastPass ticket =
                new TicketFastPass(
                        "T1",
                        20000
                );

        assertEquals(
                "FastPass",
                ticket.obtenerTipo()
        );
    }
}