package co.edu.uniquindio.proyectofinal.controller;

import co.edu.uniquindio.proyectofinal.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class TicketController {

    private final ObservableList<Ticket> listaTickets =
            FXCollections.observableArrayList();

    public TicketController(){

        cargarTicketsQuemados();
    }

    public ObservableList<Ticket> obtenerTickets(){
        return listaTickets;
    }

    public void agregarTicket(Ticket ticket){

        listaTickets.add(ticket);
    }

    public void eliminarTicket(Ticket ticket){

        listaTickets.remove(ticket);
    }

    private void cargarTicketsQuemados(){

        listaTickets.add(
                new TicketGeneral("T-001", 50000)
        );

        listaTickets.add(
                new TicketFastPass("T-002", 120000)
        );

        listaTickets.add(
                new TicketFamiliar("T-003", 200000, 4)
        );
    }
}