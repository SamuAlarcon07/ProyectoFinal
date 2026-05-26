package co.edu.uniquindio.proyectofinal.controller;

import co.edu.uniquindio.proyectofinal.model.Rol;
import co.edu.uniquindio.proyectofinal.model.Usuario;
import co.edu.uniquindio.proyectofinal.model.Zona;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class OperadorController {

    private ObservableList<Usuario> operadores = FXCollections.observableArrayList();

    public OperadorController() {

        // operadores quemados ejemplo
        Zona zona1 = new Zona("Z1", "Zona Infantil", 100);
        Zona zona2 = new Zona("Z2", "Zona Extrema", 80);

        Usuario op1 = new Usuario("op1", "123", "Operador 1", "op1@uq.com", "111", Rol.OPERADOR);
        op1.setZonaAsignada(zona1);

        Usuario op2 = new Usuario("op2", "123", "Operador 2", "op2@uq.com", "222", Rol.OPERADOR);
        op2.setZonaAsignada(zona2);

        operadores.addAll(op1, op2);
    }

    public ObservableList<Usuario> getOperadores() {
        return operadores;
    }

    public void asignarZona(Usuario operador, Zona zona) {
        operador.setZonaAsignada(zona);
    }
}