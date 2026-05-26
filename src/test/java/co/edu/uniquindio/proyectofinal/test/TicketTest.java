package co.edu.uniquindio.proyectofinal.test;

import co.edu.uniquindio.proyectofinal.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TicketTest {

    @Test
    public void crearTicketGeneral() {

        Ticket ticket = new TicketGeneral(
                "T01",
                50000
        );

        assertEquals(
                50000,
                ticket.getPrecio()
        );
    }

    @Test
    public void crearTicketFastPass() {

        Ticket ticket = new TicketFastPass(
                "T02",
                100000
        );

        assertEquals(
                100000,
                ticket.getPrecio()
        );
    }
}