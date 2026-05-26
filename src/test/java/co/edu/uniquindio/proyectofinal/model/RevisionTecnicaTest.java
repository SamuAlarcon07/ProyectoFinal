package co.edu.uniquindio.proyectofinal.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class RevisionTecnicaTest {

    @Test
    public void completarRevisionTest() {

        Operador operador =
                new Operador(
                        "Luis",
                        "1",
                        30,
                        "OP1",
                        1000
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

        RevisionTecnica revision =
                new RevisionTecnica(
                        "REV1",
                        LocalDate.now(),
                        "Todo bien",
                        operador,
                        atraccion
                );

        revision.completarRevision();

        assertEquals(
                EstadoAtraccion.ACTIVA,
                atraccion.getEstado()
        );
    }
}