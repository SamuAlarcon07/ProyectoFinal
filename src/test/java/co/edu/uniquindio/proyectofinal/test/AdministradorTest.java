package co.edu.uniquindio.proyectofinal.test;

import co.edu.uniquindio.proyectofinal.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AdministradorTest {

    // =========================
    // CREAR ADMINISTRADOR
    // =========================
    @Test
    public void crearAdministrador() {

        Administrador admin = new Administrador(
                "Carlos Admin",
                "1090000000",
                35,
                "ADM001"
        );

        assertEquals(
                "Carlos Admin",
                admin.getNombre()
        );
    }

    // =========================
    // ACTIVAR ATRACCIÓN
    // =========================
    @Test
    public void activarAtraccion() {

        Atraccion atraccion = new Atraccion(
                "Montaña Rusa",
                20,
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
    // CAMBIAR ESTADO ATRACCIÓN
    // =========================
    @Test
    public void cambiarEstadoAtraccion() {

        Atraccion atraccion = new Atraccion(
                "Río Salvaje",
                15,
                8,
                TipoAtraccion.ACUATICA,
                EstadoAtraccion.ACTIVA
        );

        atraccion.setEstado(
                EstadoAtraccion.EN_MANTENIMIENTO
        );

        assertEquals(
                EstadoAtraccion.EN_MANTENIMIENTO,
                atraccion.getEstado()
        );
    }

    // =========================
    // ASIGNAR ZONA
    // =========================
    @Test
    public void asignarZonaAdministrador() {

        Usuario admin = new Usuario(
                "admin1",
                "1234",
                "Administrador",
                "admin@gmail.com",
                "3000000000",
                Rol.ADMIN
        );

        Zona zona = new Zona(
                "EXT",
                "Zona Extrema",
                500
        );

        admin.setZonaAsignada(zona);

        assertEquals(
                zona,
                admin.getZonaAsignada()
        );
    }
}