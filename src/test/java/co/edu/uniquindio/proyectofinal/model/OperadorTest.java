package co.edu.uniquindio.proyectofinal.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OperadorTest {

    @Test
    public void registrarRevisionTest() {

        Operador operador =
                new Operador(
                        "Luis",
                        "123",
                        30,
                        "OP1",
                        2000000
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

        atraccion.setEstado(
                EstadoAtraccion.EN_MANTENIMIENTO
        );

        atraccion.setContadorVisitantes(500);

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