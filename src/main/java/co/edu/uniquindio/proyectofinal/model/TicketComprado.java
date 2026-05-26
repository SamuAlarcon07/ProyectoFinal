package co.edu.uniquindio.proyectofinal.model;

public class TicketComprado {

    private String tipo;
    private int cantidad;
    private int total;
    private String metodoPago;
    private String fecha;

    public TicketComprado(String tipo, int cantidad, int total, String metodoPago, String fecha) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.total = total;
        this.metodoPago = metodoPago;
        this.fecha = fecha;
    }

    public String getTipo() { return tipo; }
    public int getCantidad() { return cantidad; }
    public int getTotal() { return total; }
    public String getMetodoPago() { return metodoPago; }
    public String getFecha() { return fecha; }
}