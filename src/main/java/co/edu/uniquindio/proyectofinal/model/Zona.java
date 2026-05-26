package co.edu.uniquindio.proyectofinal.model;

import java.util.ArrayList;
import java.util.List;

public class Zona {

    private String id;
    private String nombre;
    private int capacidadMaxima;

    private List<Atraccion> atracciones;

    public Zona(String id, String nombre, int capacidadMaxima) {

        this.id = id;
        this.nombre = nombre;
        this.capacidadMaxima = capacidadMaxima;

        atracciones = new ArrayList<>();
    }

    // ================= MÉTODOS =================

    public void agregarAtraccion(Atraccion atraccion){

        atracciones.add(atraccion);
    }

    // ================= GETTERS =================

    public String getId() {
        return id;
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

    // 🔥 ESTO SOLUCIONA EL COMBOBOX
    @Override
    public String toString() {
        return nombre;
    }
}