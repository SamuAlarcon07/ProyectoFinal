package co.edu.uniquindio.proyectofinal.test;

import co.edu.uniquindio.proyectofinal.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AtraccionTest {

    // =========================
    // VALIDAR EDAD MÍNIMA
    // =========================
    @Test
    public void validarEdadMinima() {

        Atraccion atraccion = new Atraccion(
                "Montaña Rusa",
                20,
                18,
                TipoAtraccion.MECANICA_ALTURA,
                EstadoAtraccion.ACTIVA
        );

        Visitante visitante = new Visitante(
                "Samuel",
                "123",
                15,
                1.75,
                50000
        );

        boolean resultado =
                atraccion.puedeAcceder(visitante);

        assertFalse(resultado);
    }

    // =========================
    // VALIDAR ALTURA MÍNIMA
    // =========================
    @Test
    public void validarAlturaMinima() {

        Atraccion atraccion = new Atraccion(
                "Torre Extrema",
                20,
                12,
                TipoAtraccion.EXTREMA,
                EstadoAtraccion.ACTIVA
        );

        atraccion.setAlturaMinima(1.70);

        Visitante visitante = new Visitante(
                "Laura",
                "456",
                18,
                1.50,
                80000
        );

        boolean resultado =
                atraccion.puedeAcceder(visitante);

        assertFalse(resultado);
    }

    // =========================
    // VALIDAR SALDO
    // =========================
    @Test
    public void validarSaldoInsuficiente() {

        Atraccion atraccion = new Atraccion(
                "Río Salvaje",
                15,
                10,
                TipoAtraccion.ACUATICA,
                EstadoAtraccion.ACTIVA
        );

        atraccion.setCostoAdicional(50000);

        Visitante visitante = new Visitante(
                "Carlos",
                "789",
                20,
                1.80,
                10000
        );

        boolean resultado =
                atraccion.puedeAcceder(visitante);

        assertFalse(resultado);
    }

    // =========================
    // VALIDAR ACCESO CORRECTO
    // =========================
    @Test
    public void validarAccesoPermitido() {

        Atraccion atraccion = new Atraccion(
                "Carrusel",
                30,
                5,
                TipoAtraccion.INFANTIL,
                EstadoAtraccion.ACTIVA
        );

        atraccion.setAlturaMinima(1.00);
        atraccion.setCostoAdicional(5000);

        Visitante visitante = new Visitante(
                "Ana",
                "321",
                12,
                1.40,
                50000
        );

        boolean resultado =
                atraccion.puedeAcceder(visitante);

        assertTrue(resultado);
    }

    // =========================
    // VALIDAR MANTENIMIENTO
    // =========================
    @Test
    public void validarMantenimientoAutomatico() {

        Atraccion atraccion = new Atraccion(
                "Caída Libre",
                20,
                14,
                TipoAtraccion.MECANICA_ALTURA,
                EstadoAtraccion.ACTIVA
        );

        atraccion.setContadorVisitantes(500);

        atraccion.validarMantenimiento();

        assertEquals(
                EstadoAtraccion.EN_MANTENIMIENTO,
                atraccion.getEstado()
        );
    }

    // =========================
    // VALIDAR CIERRE POR CLIMA
    // =========================
    @Test
    public void validarCierrePorClima() {

        Atraccion atraccion = new Atraccion(
                "Rápidos",
                15,
                10,
                TipoAtraccion.ACUATICA,
                EstadoAtraccion.ACTIVA
        );

        atraccion.cerrarPorClima();

        assertEquals(
                EstadoAtraccion.CERRADA,
                atraccion.getEstado()
        );
    }

    // =========================
    // VALIDAR REABRIR ATRACCIÓN
    // =========================
    @Test
    public void validarReabrirAtraccion() {

        Atraccion atraccion = new Atraccion(
                "Casa Terror",
                10,
                12,
                TipoAtraccion.EXTREMA,
                EstadoAtraccion.CERRADA
        );

        atraccion.abrirAtraccion();

        assertEquals(
                EstadoAtraccion.ACTIVA,
                atraccion.getEstado()
        );
    }

    // =========================
    // VALIDAR COLA VIRTUAL
    // =========================
    @Test
    public void validarIngresoColaVirtual() {

        Atraccion atraccion = new Atraccion(
                "Montaña",
                20,
                10,
                TipoAtraccion.EXTREMA,
                EstadoAtraccion.ACTIVA
        );

        Visitante visitante = new Visitante(
                "Mateo",
                "999",
                18,
                1.80,
                100000
        );

        boolean resultado =
                atraccion.agregarACola(visitante);

        assertTrue(resultado);
    }

    // =========================
    // VALIDAR LLAMAR SIGUIENTE
    // =========================
    @Test
    public void validarLlamarSiguiente() {

        Atraccion atraccion = new Atraccion(
                "Splash",
                20,
                8,
                TipoAtraccion.ACUATICA,
                EstadoAtraccion.ACTIVA
        );

        Visitante visitante = new Visitante(
                "David",
                "555",
                20,
                1.75,
                70000
        );

        atraccion.agregarACola(visitante);

        Visitante siguiente =
                atraccion.llamarSiguiente();

        assertEquals(
                visitante,
                siguiente
        );
    }
}