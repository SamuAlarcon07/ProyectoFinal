package co.edu.uniquindio.proyectofinal.model;

public abstract class Empleado extends Persona {

    protected String idEmpleado;
    protected double sueldo;

    public Empleado(String nombre, String documento,
                    int edad, String idEmpleado, double sueldo) {

        super(nombre, documento, edad);
        this.idEmpleado = idEmpleado;
        this.sueldo = sueldo;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
}

