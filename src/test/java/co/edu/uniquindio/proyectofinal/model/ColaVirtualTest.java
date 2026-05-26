package co.edu.uniquindio.proyectofinal.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ColaVirtualTest {

    @Test
    public void agregarVisitanteTest() {

        ColaVirtual cola =
                new ColaVirtual("Montaña", 2);

        Visitante visitante =
                new Visitante(
                        "Juan",
                        "1",
                        20,
                        1.80,
                        10000
                );

        assertTrue(
                cola.agregarVisitante(visitante)
        );
    }

    @Test
    public void noAgregarVisitanteColaLlenaTest() {

        ColaVirtual cola =
                new ColaVirtual("Montaña", 1);

        cola.agregarVisitante(
                new Visitante(
                        "A",
                        "1",
                        20,
                        1.70,
                        1000
                )
        );

        boolean resultado =
                cola.agregarVisitante(
                        new Visitante(
                                "B",
                                "2",
                                20,
                                1.70,
                                1000
                        )
                );

        assertFalse(resultado);
    }

    @Test
    public void atenderVisitanteTest() {

        ColaVirtual cola =
                new ColaVirtual("Montaña", 2);

        Visitante visitante =
                new Visitante(
                        "Juan",
                        "1",
                        20,
                        1.80,
                        10000
                );

        cola.agregarVisitante(visitante);

        Visitante resultado =
                cola.atenderVisitante();

        assertEquals(visitante, resultado);
    }

    @Test
    public void colaVaciaTest() {

        ColaVirtual cola =
                new ColaVirtual("Montaña", 2);

        assertTrue(cola.estaVacia());
    }}