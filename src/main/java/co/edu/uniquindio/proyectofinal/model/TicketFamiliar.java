package co.edu.uniquindio.proyectofinal.model;

public class TicketFamiliar extends Ticket {

    private int numeroPersonas;

    public TicketFamiliar(String codigo,
                          double precio,
                          int numeroPersonas) {

        super(codigo, precio);
        this.numeroPersonas = numeroPersonas;
    }

    @Override
    public String obtenerTipo() {
        return "FAMILIAR";
    }

    public int getNumeroPersonas() {
        return numeroPersonas;
    }

    public void setNumeroPersonas(int numeroPersonas) {
        this.numeroPersonas = numeroPersonas;
    }
}
