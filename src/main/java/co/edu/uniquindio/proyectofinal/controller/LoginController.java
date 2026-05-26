package co.edu.uniquindio.proyectofinal.controller;

import co.edu.uniquindio.proyectofinal.model.Usuario;
import co.edu.uniquindio.proyectofinal.model.Rol;

import java.util.List;

public class LoginController {

    private List<Usuario> usuarios = List.of(
            new Usuario(
                    "admin",
                    "1234",
                    "Administrador",
                    "admin@techpark.com",
                    "3000000000",
                    Rol.ADMIN
            ),
            new Usuario(
                    "operador",
                    "1234",
                    "Operador Principal",
                    "operador@techpark.com",
                    "3000000001",
                    Rol.OPERADOR
            ),


            new Usuario(
                    "cliente",
                    "1234",
                    "Cliente General",
                    "cliente@techpark.com",
                    "3000000002",
                    Rol.VISITANTE
            )
    );



    public Usuario login(String user, String pass) {

        return usuarios.stream()
                .filter(u -> u.getUsuario().equals(user)
                        && u.getPassword().equals(pass))
                .findFirst()
                .orElse(null);
    }
}