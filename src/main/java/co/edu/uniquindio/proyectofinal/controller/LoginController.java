package co.edu.uniquindio.proyectofinal.controller;

import co.edu.uniquindio.proyectofinal.model.Usuario;

import java.util.List;

public class LoginController {

    private final List<Usuario> usuarios = List.of(
            new Usuario("admin", "1234", "ADMIN"),
            new Usuario("cliente", "1234", "CLIENTE")
    );
}
