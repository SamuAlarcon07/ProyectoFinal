package co.edu.uniquindio.proyectofinal.controller;

import co.edu.uniquindio.proyectofinal.model.Usuario;

public class PerfilController {

    private Usuario usuarioActual;

    public PerfilController() {
        // usuario simulado (luego lo conectas a login real)
        usuarioActual = new Usuario(
                "Samuel",
                "samuel@uq.com",
                "3000000000"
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