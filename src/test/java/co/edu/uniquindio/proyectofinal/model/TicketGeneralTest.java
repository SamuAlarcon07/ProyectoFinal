package co.edu.uniquindio.proyectofinal.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TicketGeneralTest {

    @Test
    public void obtenerTipoTest() {

        TicketGeneral ticket =
                new TicketGeneral(
                        "T1",
                        10000
                );

        assertEquals(
                "General",
                ticket.obtenerTipo()
        );
    }
}