package co.edu.uniquindio.proyectofinal.model;

public class TicketGeneral extends Ticket {

    public TicketGeneral(String codigo, double precio) {
        super(codigo, precio);
    }

    @Override
    public String obtenerTipo() {
        return "General";
    }
}
