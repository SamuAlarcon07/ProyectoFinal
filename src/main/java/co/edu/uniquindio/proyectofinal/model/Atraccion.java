package co.edu.uniquindio.proyectofinal.model;

import co.edu.uniquindio.proyectofinal.model.interfaces.Accesible;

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
    }


    @Override
    public boolean permitirIngreso(Visitante visitante){

        /*
        REGLA 1:
        La atracción debe estar activa
         */

        if(estado != EstadoAtraccion.ACTIVA){
            return false;
        }

        /*
        REGLA 2:
        Validar edad mínima
         */

        if(visitante.getEdad() < edadMinima){
            return false;
        }

        /*
        REGLA 3:
        Validar altura mínima
         */

        if(visitante.getEstatura() < alturaMinima){
            return false;
        }

        /*
        REGLA 4:
        Validar capacidad máxima
         */

        if(visitantesActuales >= capacidadMaxima){
            return false;
        }

        /*
        REGLA 5:
        Validar pago adicional
         */

        if(costoAdicional > 0 &&
                visitante.getTicket() instanceof TicketGeneral){

            boolean pagoRealizado =
                    visitante.pagar(costoAdicional);

            if(!pagoRealizado){
                return false;
            }
        }

        /*
        REGLA 6:
        Prioridad FastPass
         */

        if(visitante.getTicket() instanceof TicketFastPass &&
                permiteFastPass){

            System.out.println(
                    "Ingreso prioritario FastPass"
            );
        }

        /*
        Registrar ingreso
         */

        visitantesActuales++;
        contadorVisitantes++;

        /*
        REGLA 7:
        Mantenimiento automático
         */

        validarMantenimiento();

        return true;
    }

    /*
    REGLA:
    Mantenimiento preventivo
     */

    public void validarMantenimiento(){

        if(contadorVisitantes >= 500){

            estado = EstadoAtraccion.EN_MANTENIMIENTO;

            motivoCierre =
                    "Mantenimiento preventivo automático";
        }
    }

    /*
    REGLA:
    Cierre por clima
     */

    public void cerrarPorClima(){

        if(tipo == TipoAtraccion.ACUATICA ||
                tipo == TipoAtraccion.MECANICA_ALTURA){

            estado = EstadoAtraccion.CERRADA;

            motivoCierre =
                    "Cierre por condiciones climáticas";
        }
    }

    /*
    REGLA:
    Reabrir atracción
     */

    public void abrirAtraccion(){

        estado = EstadoAtraccion.ACTIVA;

        motivoCierre = "";
    }

    /*
    REGLA:
    Liberar visitantes después del ciclo
     */

    public void finalizarCiclo(){

        visitantesActuales = 0;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoAtraccion getTipo() {
        return tipo;
    }

    public EstadoAtraccion getEstado() {
        return estado;
    }

    public void setEstado(EstadoAtraccion estado) {
        this.estado = estado;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public double getAlturaMinima() {
        return alturaMinima;
    }

    public int getEdadMinima() {
        return edadMinima;
    }

    public double getCostoAdicional() {
        return costoAdicional;
    }

    public int getContadorVisitantes() {
        return contadorVisitantes;
    }

    public void setContadorVisitantes(int contadorVisitantes) {
        this.contadorVisitantes = contadorVisitantes;
    }

    public int getTiempoEspera() {
        return tiempoEspera;
    }

    public void setTiempoEspera(int tiempoEspera) {
        this.tiempoEspera = tiempoEspera;
    }

    public String getMotivoCierre() {
        return motivoCierre;
    }

    public void setMotivoCierre(String motivoCierre) {
        this.motivoCierre = motivoCierre;
    }

    public int getVisitantesActuales() {
        return visitantesActuales;
    }

    public boolean isPermiteFastPass() {
        return permiteFastPass;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public void setEdadMinima(int edadMinima) {
        this.edadMinima = edadMinima;
    }

    public void setTipo(TipoAtraccion tipo) {
        this.tipo = tipo;
    }

}