package co.edu.uniquindio.proyectofinal.controller;

import co.edu.uniquindio.proyectofinal.model.Zona;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ZonaController {

    private ObservableList<Zona> zonas = FXCollections.observableArrayList();

    public ZonaController() {

        zonas.add(new Zona("Z1", "Zona Infantil", 100));
        zonas.add(new Zona("Z2", "Zona Extrema", 80));
        zonas.add(new Zona("Z3", "Zona Acuática", 120));
    }

    public ObservableList<Zona> getZonas() {
        return zonas;
    }

    public void agregarZona(Zona z) {
        zonas.add(z);
    }

    public void eliminarZona(Zona z) {
        zonas.remove(z);
    }
}