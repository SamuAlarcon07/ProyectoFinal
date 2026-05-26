package co.edu.uniquindio.proyectofinal.controller;

import co.edu.uniquindio.proyectofinal.model.Atraccion;
import co.edu.uniquindio.proyectofinal.model.EstadoAtraccion;
import co.edu.uniquindio.proyectofinal.model.TipoAtraccion;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class AtraccionController {

    private ObservableList<Atraccion> listaAtracciones;

    public AtraccionController() {

        listaAtracciones =
                FXCollections.observableArrayList();

        cargarAtraccionesQuemadas();
    }

    public void agregarAtraccion(Atraccion atraccion){

        listaAtracciones.add(atraccion);
    }

    public void eliminarAtraccion(Atraccion atraccion){

        listaAtracciones.remove(atraccion);
    }

    public ObservableList<Atraccion> getListaAtracciones() {

        return listaAtracciones;
    }

    private void cargarAtraccionesQuemadas(){

        listaAtracciones.add(

                new Atraccion(
                        "Montaña Rusa Extrema",
                        24,
                        14,
                        TipoAtraccion.MECANICA_ALTURA,
                        EstadoAtraccion.ACTIVA
                )
        );

        listaAtracciones.add(

                new Atraccion(
                        "Río Salvaje",
                        18,
                        10,
                        TipoAtraccion.ACUATICA,
                        EstadoAtraccion.ACTIVA
                )
        );

        listaAtracciones.add(

                new Atraccion(
                        "Casa del Terror",
                        15,
                        12,
                        TipoAtraccion.EXTREMA,
                        EstadoAtraccion.EN_MANTENIMIENTO
                )
        );

        listaAtracciones.add(

                new Atraccion(
                        "Carrusel Infantil",
                        20,
                        4,
                        TipoAtraccion.INFANTIL,
                        EstadoAtraccion.ACTIVA
                )
        );

        listaAtracciones.add(

                new Atraccion(
                        "Torre Caída Libre",
                        16,
                        16,
                        TipoAtraccion.MECANICA_ALTURA,
                        EstadoAtraccion.CERRADA
                )
        );
    }
}