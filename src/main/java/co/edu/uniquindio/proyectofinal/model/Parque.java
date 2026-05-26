package co.edu.uniquindio.proyectofinal.model;

import java.util.ArrayList;
import java.util.List;

public class Parque {

    private String nombre;

    private int capacidadMaximaParque;

    private List<Zona> zonas;
    private List<Visitante> visitantes;
    private List<Empleado> empleados;

    public Parque(String nombre) {

        this.nombre = nombre;

        this.capacidadMaximaParque = 10000;

        zonas = new ArrayList<>();
        visitantes = new ArrayList<>();
        empleados = new ArrayList<>();
    }

    public boolean validarAforoParque(){

        return visitantes.size() < capacidadMaximaParque;
    }

    public void agregarZona(Zona zona){
        zonas.add(zona);
    }

    public boolean registrarVisitante(Visitante visitante){

        if(validarAforoParque()){

            visitantes.add(visitante);
            return true;
        }

        return false;
    }

    public void agregarEmpleado(Empleado empleado){
        empleados.add(empleado);
    }

    public Atraccion buscarAtraccion(String nombre){

        for(Zona zona : zonas){

            for(Atraccion atraccion : zona.getAtracciones()){

                if(atraccion.getNombre().equalsIgnoreCase(nombre)){
                    return atraccion;
                }
            }
        }

        return null;
    }

    public List<Zona> getZonas() {
        return zonas;
    }

    public List<Visitante> getVisitantes() {
        return visitantes;
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public String getNombre() {
        return nombre;
    }
}
