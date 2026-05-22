
package co.edu.uniquindio.proyectofinal.model;

public class Operador extends Empleado {

    private Zona zonaAsignada;

    public Operador(String nombre, String documento,
                    int edad, String idEmpleado,double sueldo) {

        super(nombre, documento, edad, idEmpleado,sueldo);
    }

    public void registrarRevision(Atraccion atraccion){

        atraccion.setEstado(EstadoAtraccion.ACTIVA);
        atraccion.setContadorVisitantes(0);
    }

    public Zona getZonaAsignada() {
        return zonaAsignada;
    }

    public void setZonaAsignada(Zona zonaAsignada) {
        this.zonaAsignada = zonaAsignada;
    }
}