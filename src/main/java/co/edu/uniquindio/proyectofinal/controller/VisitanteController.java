package co.edu.uniquindio.proyectofinal.controller;

import co.edu.uniquindio.proyectofinal.model.Visitante;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class VisitanteController {

    private ObservableList<Visitante> listaVisitantes;

    public VisitanteController() {

        listaVisitantes =
                FXCollections.observableArrayList();

        cargarVisitantesQuemados();
    }

    public void agregarVisitante(Visitante visitante){

        listaVisitantes.add(visitante);
    }

    public void eliminarVisitante(Visitante visitante){

        listaVisitantes.remove(visitante);
    }

    public ObservableList<Visitante> getListaVisitantes() {

        return listaVisitantes;
    }

    private void cargarVisitantesQuemados(){

        listaVisitantes.add(

                new Visitante(
                        "Samuel Alarcon",
                        "1092457996",
                        19,
                        1.75,
                        50000
                )
        );

        listaVisitantes.add(

                new Visitante(
                        "Laura Gomez",
                        "1094765884",
                        17,
                        1.62,
                        30000
                )
        );

        listaVisitantes.add(

                new Visitante(
                        "Carlos Ruiz",
                        "10947658833",
                        22,
                        1.80,
                        100000
                )
        );
    }
}