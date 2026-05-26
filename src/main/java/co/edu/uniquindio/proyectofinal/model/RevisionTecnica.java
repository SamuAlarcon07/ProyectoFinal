package co.edu.uniquindio.proyectofinal.model;

import java.time.LocalDate;

public class RevisionTecnica {

    private String idRevision;
    private LocalDate fecha;
    private String descripcion;
    private Operador operadorResponsable;
    private Atraccion atraccion;

    public RevisionTecnica(String idRevision,
                           LocalDate fecha,
                           String descripcion,
                           Operador operadorResponsable,
                           Atraccion atraccion) {

        this.idRevision = idRevision;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.operadorResponsable = operadorResponsable;
        this.atraccion = atraccion;
    }

    public void completarRevision(){

        atraccion.setEstado(EstadoAtraccion.ACTIVA);
        atraccion.setContadorVisitantes(0);
    }

    public String getIdRevision() {
        return idRevision;
    }

    public void setIdRevision(String idRevision) {
        this.idRevision = idRevision;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Operador getOperadorResponsable() {
        return operadorResponsable;
    }

    public void setOperadorResponsable(Operador operadorResponsable) {
        this.operadorResponsable = operadorResponsable;
    }

    public Atraccion getAtraccion() {
        return atraccion;
    }

    public void setAtraccion(Atraccion atraccion) {
        this.atraccion = atraccion;
    }
}
