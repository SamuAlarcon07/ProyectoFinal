package co.edu.uniquindio.proyectofinal.test;

import co.edu.uniquindio.proyectofinal.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {

    // =========================
    // CREAR USUARIO
    // =========================
    @Test
    public void crearUsuarioCorrectamente() {

        Usuario usuario = new Usuario(
                "samuel123",
                "1234",
                "Samuel Alarcon",
                "samuel@gmail.com",
                "3100000000",
                Rol.VISITANTE
        );

        assertEquals(
                "Samuel Alarcon",
                usuario.getNombre()
        );

        assertEquals(
                "samuel@gmail.com",
                usuario.getCorreo()
        );

        assertEquals(
                Rol.VISITANTE,
                usuario.getRol()
        );
    }

    // =========================
    // CAMBIAR NOMBRE
    // =========================
    @Test
    public void cambiarNombreUsuario() {

        Usuario usuario = new Usuario(
                "samuel123",
                "1234",
                "Samuel",
                "samuel@gmail.com",
                "3100000000",
                Rol.VISITANTE
        );

        usuario.setNombre("Samuel Alarcon");

        assertEquals(
                "Samuel Alarcon",
                usuario.getNombre()
        );
    }

    // =========================
    // CAMBIAR CORREO
    // =========================
    @Test
    public void cambiarCorreoUsuario() {

        Usuario usuario = new Usuario(
                "samuel123",
                "1234",
                "Samuel",
                "correo1@gmail.com",
                "3100000000",
                Rol.VISITANTE
        );

        usuario.setCorreo("nuevo@gmail.com");

        assertEquals(
                "nuevo@gmail.com",
                usuario.getCorreo()
        );
    }

    // =========================
    // CAMBIAR TELÉFONO
    // =========================
    @Test
    public void cambiarTelefonoUsuario() {

        Usuario usuario = new Usuario(
                "samuel123",
                "1234",
                "Samuel",
                "samuel@gmail.com",
                "3000000000",
                Rol.VISITANTE
        );

        usuario.setTelefono("3111111111");

        assertEquals(
                "3111111111",
                usuario.getTelefono()
        );
    }

    // =========================
    // CAMBIAR PASSWORD
    // =========================
    @Test
    public void cambiarPasswordUsuario() {

        Usuario usuario = new Usuario(
                "samuel123",
                "1234",
                "Samuel",
                "samuel@gmail.com",
                "3100000000",
                Rol.VISITANTE
        );

        usuario.setPassword("5678");

        assertEquals(
                "5678",
                usuario.getPassword()
        );
    }

    // =========================
    // ASIGNAR ZONA
    // =========================
    @Test
    public void asignarZonaUsuario() {

        Usuario usuario = new Usuario(
                "operador1",
                "1234",
                "Carlos",
                "carlos@gmail.com",
                "3200000000",
                Rol.OPERADOR
        );

        Zona zona = new Zona(
                "INF",
                "Zona Infantil",
                300
        );

        usuario.setZonaAsignada(zona);

        assertEquals(
                zona,
                usuario.getZonaAsignada()
        );
    }
}