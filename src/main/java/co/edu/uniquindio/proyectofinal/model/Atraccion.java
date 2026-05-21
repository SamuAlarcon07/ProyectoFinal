package co.edu.uniquindio.proyectofinal.model;

public class Atraccion {

    private String id;
    private String nombre;
    private TipoAtraccion tipo;
    private int capacidadMaxima;
    private double alturaMinima;
    private int edadMinima;
    private double costoAdicional;
    private int contadorVisitantes;
    private int tiempoEspera;
    private EstadoAtraccion estado;

    public Atraccion(String id, String nombre,
                     TipoAtraccion tipo,
                     int capacidadMaxima,
                     double alturaMinima,
                     int edadMinima,
                     double costoAdicional) {

        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.capacidadMaxima = capacidadMaxima;
        this.alturaMinima = alturaMinima;
        this.edadMinima = edadMinima;
        this.costoAdicional = costoAdicional;
        this.estado = EstadoAtraccion.ACTIVA;
    }

    public boolean permitirIngreso(Visitante visitante){

        if(estado != EstadoAtraccion.ACTIVA){
            return false;
        }

        if(visitante.getEdad() < edadMinima){
            return false;
        }

        if(visitante.getEstatura() < alturaMinima){
            return false;
        }

        if(costoAdicional > 0 &&
                visitante.getTicket() instanceof TicketGeneral){

            return visitante.pagar(costoAdicional);
        }

        contadorVisitantes++;

        validarMantenimiento();

        return true;
    }

    public void validarMantenimiento(){

        if(contadorVisitantes >= 500){
            estado = EstadoAtraccion.EN_MANTENIMIENTO;
        }
    }

    public void cerrarPorClima(){

        if(tipo == TipoAtraccion.ACUATICA ||
                tipo == TipoAtraccion.MECANICA_ALTURA){
            estado = EstadoAtraccion.CERRADA;
        }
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

    public int getContadorVisitantes() {
        return contadorVisitantes;
    }

    public void setContadorVisitantes(int contadorVisitantes) {
        this.contadorVisitantes = contadorVisitantes;
    }
}