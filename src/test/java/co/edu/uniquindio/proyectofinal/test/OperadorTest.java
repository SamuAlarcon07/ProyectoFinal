package co.edu.uniquindio.proyectofinal.test;

import co.edu.uniquindio.proyectofinal.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OperadorTest {

    @Test
    public void registrarRevisionTecnica() {

        Atraccion atraccion = new Atraccion(
                "Montaña",
                20,
                12,
                TipoAtraccion.EXTREMA,
                EstadoAtraccion.EN_MANTENIMIENTO
        );

        atraccion.setContadorVisitantes(500);

        Operador operador = new Operador(
                "Juan",
                "123",
                30,
                "EMP01"
        );

        operador.registrarRevision(atraccion);

        assertEquals(
                EstadoAtraccion.ACTIVA,
                atraccion.getEstado()
        );

        assertEquals(
                0,
                atraccion.getContadorVisitantes()
        );
    }
}