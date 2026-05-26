package co.edu.uniquindio.proyectofinal.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NotificacionTest {

    @Test
    public void crearNotificacionTest() {

        Notificacion notificacion =
                new Notificacion(
                        "Promo",
                        "Descuento"
                );

        assertEquals(
                "Promo",
                notificacion.getTitulo()
        );

        assertEquals(
                "Descuento",
                notificacion.getMensaje()
        );

        assertNotNull(
                notificacion.getFecha()
        );
    }

    @Test
    public void settersTest() {

        Notificacion notificacion =
                new Notificacion(
                        "A",
                        "B"
                );

        notificacion.setTitulo("Nuevo");
        notificacion.setMensaje("Mensaje");

        assertEquals(
                "Nuevo",
                notificacion.getTitulo()
        );

        assertEquals(
                "Mensaje",
                notificacion.getMensaje()
        );
    }
}