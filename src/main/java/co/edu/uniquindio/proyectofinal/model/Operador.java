package co.edu.uniquindio.proyectofinal.model;

public class Operador extends Empleado {

    private Zona zonaAsignada;

    public Operador(String nombre,
                    String documento,
                    int edad,
                    String idEmpleado) {

        super(nombre, documento, edad, idEmpleado);
    }

    public void registrarRevision(Atraccion atraccion){

        atraccion.setEstado(
                EstadoAtraccion.ACTIVA
        );

        atraccion.setContadorVisitantes(0);

        atraccion.setMotivoCierre("");
    }

    public Zona getZonaAsignada() {
        return zonaAsignada;
    }

    public void setZonaAsignada(Zona zonaAsignada) {
        this.zonaAsignada = zonaAsignada;
    }
}