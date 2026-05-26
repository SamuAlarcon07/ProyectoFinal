package co.edu.uniquindio.proyectofinal.model;

import java.util.ArrayList;
import java.util.List;

public class Zona {

    private String nombre;
    private int capacidadMaxima;
    private int visitantesActuales;

    private List<Atraccion> atracciones;
    private List<Operador> operadores;

    public Zona(String nombre, int capacidadMaxima) {

        this.nombre = nombre;
        this.capacidadMaxima = capacidadMaxima;

        atracciones = new ArrayList<>();
        operadores = new ArrayList<>();
    }

    public boolean validarCapacidadZona(){

        return visitantesActuales < capacidadMaxima;
    }

    public void agregarAtraccion(Atraccion atraccion){
        atracciones.add(atraccion);
    }

    public void agregarOperador(Operador operador){
        operadores.add(operador);
    }

    public String getNombre() {
        return nombre;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public List<Atraccion> getAtracciones() {
        return atracciones;
    }

    public List<Operador> getOperadores() {
        return operadores;
    }
}
