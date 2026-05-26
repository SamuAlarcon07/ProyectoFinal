package co.edu.uniquindio.proyectofinal.model;

public class ItemCarrito {

    private String tipo;
    private int cantidad;
    private int precioUnitario;

    public ItemCarrito(String tipo, int cantidad, int precioUnitario) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getTipo() {
        return tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getPrecioUnitario() {
        return precioUnitario;
    }

    public int getTotal() {
        return cantidad * precioUnitario;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}