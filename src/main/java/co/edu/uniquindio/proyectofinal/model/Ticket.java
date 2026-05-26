package co.edu.uniquindio.proyectofinal.model;

public abstract class Ticket {

    protected String codigo;
    protected double precio;

    public Ticket(String codigo, double precio) {
        this.codigo = codigo;
        this.precio = precio;
    }

    public abstract String obtenerTipo();

    public String getCodigo() {
        return codigo;
    }

    public double getPrecio() {
        return precio;
    }
}
