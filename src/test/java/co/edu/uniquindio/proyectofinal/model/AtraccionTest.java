package co.edu.uniquindio.proyectofinal.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AtraccionTest {

    @Test
    public void permitirIngresoCorrectamenteTest() {

        Atraccion atraccion =
                new Atraccion(
                        "1",
                        "Montaña",
                        TipoAtraccion.EXTREMA,
                        10,
                        1.50,
                        18,
                        0,
                        false
                );

        Visitante visitante =
                new Visitante(
                        "Juan",
                        "111",
                        20,
                        1.80,
                        10000
                );

        visitante.setTicket(
                new TicketGeneral("T1", 5000)
        );

        boolean resultado =
                atraccion.permitirIngreso(visitante);

        assertTrue(resultado);
    }

    @Test
    public void noPermitirIngresoPorEdadTest() {

        Atraccion atraccion =
                new Atraccion(
                        "1",
                        "Montaña",
                        TipoAtraccion.EXTREMA,
                        10,
                        1.50,
                        18,
                        0,
                        false
                );

        Visitante visitante =
                new Visitante(
                        "Juan",
                        "111",
                        15,
                        1.80,
                        10000
                );

        visitante.setTicket(
                new TicketGeneral("T1", 5000)
        );

        assertFalse(
                atraccion.permitirIngreso(visitante)
        );
    }

    @Test
    public void cerrarPorClimaTest() {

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

        atraccion.cerrarPorClima();

        assertEquals(
                EstadoAtraccion.CERRADA,
                atraccion.getEstado()
        );
    }

    @Test
    public void abrirAtraccionTest() {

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

        atraccion.setEstado(
                EstadoAtraccion.CERRADA
        );

        atraccion.abrirAtraccion();

        assertEquals(
                EstadoAtraccion.ACTIVA,
                atraccion.getEstado()
        );
    }

    @Test
    public void finalizarCicloTest() {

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

        Visitante visitante =
                new Visitante(
                        "Juan",
                        "1",
                        20,
                        1.80,
                        10000
                );

        visitante.setTicket(
                new TicketGeneral("T1", 1000)
        );

        atraccion.permitirIngreso(visitante);

        atraccion.finalizarCiclo();

        assertEquals(
                0,
                atraccion.getVisitantesActuales()
        );
    }

    @Test
    public void validarMantenimientoTest() {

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

        atraccion.setContadorVisitantes(500);

        atraccion.validarMantenimiento();

        assertEquals(
                EstadoAtraccion.EN_MANTENIMIENTO,
                atraccion.getEstado()
        );
    }
}