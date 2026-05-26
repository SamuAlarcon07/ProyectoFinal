package co.edu.uniquindio.proyectofinal.model;

import java.util.ArrayList;

public class ColaVirtual {

    private String nombreAtraccion;
    private ArrayList<Visitante> colaVisitantes;
    private int capacidadMaxima;

    public ColaVirtual(String nombreAtraccion,
                       int capacidadMaxima) {

        this.nombreAtraccion = nombreAtraccion;
        this.capacidadMaxima = capacidadMaxima;
        this.colaVisitantes = new ArrayList<>();
    }

    public String getNombreAtraccion() {
        return nombreAtraccion;
    }

    public void setNombreAtraccion(String nombreAtraccion) {
        this.nombreAtraccion = nombreAtraccion;
    }

    public ArrayList<Visitante> getColaVisitantes() {
        return colaVisitantes;
    }

    public void setColaVisitantes(ArrayList<Visitante> colaVisitantes) {
        this.colaVisitantes = colaVisitantes;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public boolean agregarVisitante(Visitante visitante){

        if(colaVisitantes.size() < capacidadMaxima){

            colaVisitantes.add(visitante);

            return true;
        }

        return false;
    }


    public Visitante atenderVisitante(){

        if(!colaVisitantes.isEmpty()){

            return colaVisitantes.remove(0);
        }

        return null;
    }


    public int obtenerCantidadPersonas(){

        return colaVisitantes.size();
    }


    public boolean estaVacia(){

        return colaVisitantes.isEmpty();
    }

    @Override
    public String toString() {
        return "ColaVirtual{" +
                "nombreAtraccion='" + nombreAtraccion + '\'' +
                ", capacidadMaxima=" + capacidadMaxima +
                ", personasEnCola=" + colaVisitantes.size() +
                '}';
    }
}