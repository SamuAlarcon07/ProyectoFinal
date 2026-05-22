package co.edu.uniquindio.proyectofinal.model;

public class TicketFastPass extends Ticket {

    public TicketFastPass(String codigo, double precio) {
        super(codigo, precio);
    }

    @Override
    public String obtenerTipo() {
        return "FastPass";
    }
}