package co.edu.uniquindio.proyectofinal.model;

public abstract class Empleado extends Persona {

    protected String idEmpleado;
    protected double sueldo;

    public Empleado(String nombre, String documento,
                    int edad, String idEmpleado) {

        super(nombre, documento, edad);
        this.idEmpleado = idEmpleado;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }
}