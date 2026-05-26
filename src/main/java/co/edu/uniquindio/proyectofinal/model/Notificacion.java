package co.edu.uniquindio.proyectofinal.model;

import co.edu.uniquindio.proyectofinal.model.interfaces.Notificable;

import java.time.LocalDateTime;

public class Notificacion implements Notificable{

    private String titulo;
    private String mensaje;
    private LocalDateTime fecha;

    public Notificacion(String titulo,
                        String mensaje) {

        this.titulo = titulo;
        this.mensaje = mensaje;
        this.fecha = LocalDateTime.now();
    }

    public void enviarNotificacion(Visitante visitante){

        System.out.println(
                "Notificación enviada a "
                        + visitante.getNombre()
                        + ": "
                        + mensaje
        );
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    @Override
    public void enviarNotificacion() {

        System.out.println(
                titulo + ": " + mensaje
        );
    }
}
