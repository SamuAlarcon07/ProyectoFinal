package co.edu.uniquindio.proyectofinal.controller;

import co.edu.uniquindio.proyectofinal.model.*;

import java.util.ArrayList;
import java.util.List;

public class ReporteController {

    private final List<Visitante> visitantes;
    private final List<Ticket> tickets;

    public ReporteController() {

        visitantes = new ArrayList<>();
        tickets = new ArrayList<>();

        cargarDatosDemo();
    }

    private void cargarDatosDemo() {

        // VISITANTES
        visitantes.add(
                new Visitante(
                        "Samuel Alarcon",
                        "1001",
                        19,
                        1.75,
                        50000
                )
        );

        visitantes.add(
                new Visitante(
                        "Laura Gomez",
                        "1002",
                        17,
                        1.62,
                        30000
                )
        );

        visitantes.add(
                new Visitante(
                        "Carlos Ruiz",
                        "1003",
                        22,
                        1.80,
                        100000
                )
        );

        visitantes.add(
                new Visitante(
                        "Andrea Lopez",
                        "1004",
                        20,
                        1.68,
                        75000
                )
        );

        // TICKETS
        tickets.add(
                new TicketGeneral("T-001", 50000)
        );

        tickets.add(
                new TicketFastPass("T-002", 120000)
        );

        tickets.add(
                new TicketFamiliar("T-003", 200000, 4)
        );

        tickets.add(
                new TicketGeneral("T-004", 50000)
        );

        tickets.add(
                new TicketFamiliar("T-005", 180000, 3)
        );
    }

    // =========================
    // REPORTES
    // =========================

    public int obtenerTotalVisitantes() {

        return visitantes.size();
    }

    public int obtenerTotalTickets() {

        return tickets.size();
    }

    public double obtenerIngresosTotales() {

        double ingresos = 0;

        for(Ticket ticket : tickets){

            ingresos += ticket.getPrecio();
        }

        return ingresos;
    }

    public int obtenerCantidadGeneral() {

        int contador = 0;

        for(Ticket ticket : tickets){

            if(ticket instanceof TicketGeneral){

                contador++;
            }
        }

        return contador;
    }

    public int obtenerCantidadFastPass() {

        int contador = 0;

        for(Ticket ticket : tickets){

            if(ticket instanceof TicketFastPass){

                contador++;
            }
        }

        return contador;
    }

    public int obtenerCantidadFamiliar() {

        int contador = 0;

        for(Ticket ticket : tickets){

            if(ticket instanceof TicketFamiliar){

                contador++;
            }
        }

        return contador;
    }
}