package co.edu.uniquindio.proyectofinal.model;

import java.util.ArrayList;
import java.util.List;

public class Visitante extends Persona {

    private double estatura;
    private double saldoVirtual;
    private Ticket ticket;
    private List<Atraccion> favoritas;

    public Visitante(String nombre, String documento, int edad,
                     double estatura, double saldoVirtual) {

        super(nombre, documento, edad);

        this.estatura = estatura;
        this.saldoVirtual = saldoVirtual;
        this.favoritas = new ArrayList<>();
    }

    public boolean pagar(double valor) {

        if (saldoVirtual >= valor) {
            saldoVirtual -= valor;
            return true;
        }
        return false;
    }

    public void agregarFavorita(Atraccion atraccion) {
        favoritas.add(atraccion);
    }

    // 🔥 IMPORTANTE PARA TABLEVIEW / COMBOBOX
    @Override
    public String toString() {
        return getNombre();
    }

    // ================= GETTERS Y SETTERS =================

    public double getEstatura() {
        return estatura;
    }

    public void setEstatura(double estatura) {
        this.estatura = estatura;
    }

    public double getSaldoVirtual() {
        return saldoVirtual;
    }

    public void setSaldoVirtual(double saldoVirtual) {
        this.saldoVirtual = saldoVirtual;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public List<Atraccion> getFavoritas() {
        return favoritas;
    }
}