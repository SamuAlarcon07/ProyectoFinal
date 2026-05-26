package co.edu.uniquindio.proyectofinal.controller;

import co.edu.uniquindio.proyectofinal.model.Atraccion;
import co.edu.uniquindio.proyectofinal.model.EstadoAtraccion;
import co.edu.uniquindio.proyectofinal.model.TipoAtraccion;
import co.edu.uniquindio.proyectofinal.model.Zona;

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

        // ================= ZONAS =================

        Zona extrema = new Zona(
                "Z1",
                "Zona Extrema",
                200
        );

        Zona acuatica = new Zona(
                "Z2",
                "Zona Acuática",
                300
        );

        Zona infantil = new Zona(
                "Z3",
                "Zona Infantil",
                150
        );

        // ================= ATRACCIÓN 1 =================

        Atraccion montana = new Atraccion(
                "Montaña Rusa Extrema",
                24,
                14,
                TipoAtraccion.MECANICA_ALTURA,
                EstadoAtraccion.ACTIVA
        );

        montana.setAlturaMinima(1.60);
        montana.setCostoAdicional(15000);
        montana.setZona(extrema);

        listaAtracciones.add(montana);

        // ================= ATRACCIÓN 2 =================

        Atraccion rio = new Atraccion(
                "Río Salvaje",
                18,
                10,
                TipoAtraccion.ACUATICA,
                EstadoAtraccion.ACTIVA
        );

        rio.setAlturaMinima(1.40);
        rio.setCostoAdicional(10000);
        rio.setZona(acuatica);

        listaAtracciones.add(rio);

        // ================= ATRACCIÓN 3 =================

        Atraccion terror = new Atraccion(
                "Casa del Terror",
                15,
                12,
                TipoAtraccion.EXTREMA,
                EstadoAtraccion.EN_MANTENIMIENTO
        );

        terror.setAlturaMinima(1.50);
        terror.setCostoAdicional(5000);
        terror.setZona(extrema);

        listaAtracciones.add(terror);

        // ================= ATRACCIÓN 4 =================

        Atraccion carrusel = new Atraccion(
                "Carrusel Infantil",
                20,
                4,
                TipoAtraccion.INFANTIL,
                EstadoAtraccion.ACTIVA
        );

        carrusel.setAlturaMinima(1.00);
        carrusel.setCostoAdicional(0);
        carrusel.setZona(infantil);

        listaAtracciones.add(carrusel);

        // ================= ATRACCIÓN 5 =================

        Atraccion torre = new Atraccion(
                "Torre Caída Libre",
                16,
                16,
                TipoAtraccion.MECANICA_ALTURA,
                EstadoAtraccion.CERRADA
        );

        torre.setAlturaMinima(1.70);
        torre.setCostoAdicional(20000);
        torre.setZona(extrema);

        listaAtracciones.add(torre);
    }
}