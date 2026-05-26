package co.edu.uniquindio.proyectofinal.model;

import co.edu.uniquindio.proyectofinal.model.interfaces.Accesible;
import java.util.LinkedList;
import java.util.Queue;

public class Atraccion implements Accesible {

    private String id;
    private String nombre;

    private TipoAtraccion tipo;
    private EstadoAtraccion estado;

    private int capacidadMaxima;
    private double alturaMinima;
    private int edadMinima;

    private double costoAdicional;

    private int contadorVisitantes;
    private int tiempoEspera;

    private int visitantesActuales;

    private boolean permiteFastPass;

    private String motivoCierre;

    private Zona zona;

    private Queue<Visitante> colaVirtual;

    public Atraccion(String nombre,
                     int capacidadMaxima,
                     int edadMinima,
                     TipoAtraccion tipo,
                     EstadoAtraccion estado) {

        this.nombre = nombre;
        this.capacidadMaxima = capacidadMaxima;
        this.edadMinima = edadMinima;
        this.tipo = tipo;
        this.estado = estado;

        this.id = "";
        this.alturaMinima = 0;
        this.costoAdicional = 0;
        this.permiteFastPass = false;

        this.contadorVisitantes = 0;
        this.visitantesActuales = 0;
        this.tiempoEspera = 0;

        colaVirtual = new LinkedList<>();
    }

    // ================= VALIDACIÓN PRINCIPAL =================
    @Override
    public boolean permitirIngreso(Visitante visitante) {

        if (estado != EstadoAtraccion.ACTIVA) return false;

        if (visitante.getEdad() < edadMinima) return false;

        if (visitante.getEstatura() < alturaMinima) return false;

        if (visitantesActuales >= capacidadMaxima) return false;

        if (costoAdicional > 0 &&
                visitante.getTicket() instanceof TicketGeneral) {

            if (!visitante.pagar(costoAdicional)) {
                return false;
            }
        }

        if (visitante.getTicket() instanceof TicketFastPass &&
                permiteFastPass) {
            System.out.println("Ingreso FastPass");
        }

        visitantesActuales++;
        contadorVisitantes++;

        validarMantenimiento();

        return true;
    }

    // ================= VALIDACIÓN SIMULADOR =================
    public boolean puedeAcceder(Visitante v) {

        if (estado != EstadoAtraccion.ACTIVA) return false;

        if (v.getEdad() < edadMinima) return false;

        if (v.getEstatura() < alturaMinima) return false;

        if (v.getSaldoVirtual() < costoAdicional) return false;

        return true;
    }

    // ================= REGLAS =================
    public void validarMantenimiento() {

        if (contadorVisitantes >= 500) {
            estado = EstadoAtraccion.EN_MANTENIMIENTO;
            motivoCierre = "Mantenimiento preventivo automático";
        }
    }

    public void cerrarPorClima() {

        if (tipo == TipoAtraccion.ACUATICA ||
                tipo == TipoAtraccion.MECANICA_ALTURA) {

            estado = EstadoAtraccion.CERRADA;
            motivoCierre = "Cierre por clima";
        }
    }

    public boolean agregarACola(Visitante visitante){

        if(!puedeAcceder(visitante)){
            return false;
        }

        colaVirtual.add(visitante);

        tiempoEspera = colaVirtual.size() * 3;

        return true;
    }
    public Visitante llamarSiguiente(){

        if(colaVirtual.isEmpty()){
            return null;
        }

        Visitante siguiente =
                colaVirtual.poll();

        tiempoEspera =
                colaVirtual.size() * 3;

        return siguiente;
    }

    public void setMotivoCierre(String motivoCierre) {
        this.motivoCierre = motivoCierre;
    }

    public void abrirAtraccion() {
        estado = EstadoAtraccion.ACTIVA;
        motivoCierre = "";
    }

    public void finalizarCiclo() {
        visitantesActuales = 0;
    }

    // ================= GETTERS Y SETTERS =================

    public Queue<Visitante> getColaVirtual() {
        return colaVirtual;
    }

    public int getTiempoEspera() {
        return tiempoEspera;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public int getEdadMinima() {
        return edadMinima;
    }

    public void setEdadMinima(int edadMinima) {
        this.edadMinima = edadMinima;
    }

    public double getAlturaMinima() {
        return alturaMinima;
    }

    public void setAlturaMinima(double alturaMinima) {
        this.alturaMinima = alturaMinima;
    }

    public double getCostoAdicional() {
        return costoAdicional;
    }

    public void setCostoAdicional(double costoAdicional) {
        this.costoAdicional = costoAdicional;
    }

    public int getContadorVisitantes() {
        return contadorVisitantes;
    }

    public void setTiempoEspera(int tiempoEspera) {
        this.tiempoEspera = tiempoEspera;
    }

    public void setContadorVisitantes(int contadorVisitantes) {
        this.contadorVisitantes = contadorVisitantes;
    }

    public TipoAtraccion getTipo() {
        return tipo;
    }

    public void setTipo(TipoAtraccion tipo) {
        this.tipo = tipo;
    }

    public EstadoAtraccion getEstado() {
        return estado;
    }

    public void setEstado(EstadoAtraccion estado) {
        this.estado = estado;
    }

    public Zona getZona() {
        return zona;
    }

    public void setZona(Zona zona) {
        this.zona = zona;
    }


}