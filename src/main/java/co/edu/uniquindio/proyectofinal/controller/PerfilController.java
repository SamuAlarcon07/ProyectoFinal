package co.edu.uniquindio.proyectofinal.controller;

import co.edu.uniquindio.proyectofinal.model.Usuario;
import co.edu.uniquindio.proyectofinal.model.Rol;

public class PerfilController {

    private Usuario usuarioActual;

    public PerfilController() {

        usuarioActual = new Usuario(
                "samuel",
                "1234",
                "Samuel",
                "samuel@uq.com",
                "3000000000",
                Rol.VISITANTE
        );
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public void actualizarUsuario(String nombre, String correo, String telefono) {

        usuarioActual.setNombre(nombre);
        usuarioActual.setCorreo(correo);
        usuarioActual.setTelefono(telefono);
    }
}