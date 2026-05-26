package co.edu.uniquindio.proyectofinal.viewController;

import co.edu.uniquindio.proyectofinal.controller.ZonaController;
import co.edu.uniquindio.proyectofinal.model.Zona;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ZonaViewController {

    @FXML private TextField txtId;
    @FXML private TextField txtNombre;
    @FXML private TextField txtCapacidad;

    @FXML private TableView<Zona> tablaZonas;
    @FXML private TableColumn<Zona, String> colId;
    @FXML private TableColumn<Zona, String> colNombre;
    @FXML private TableColumn<Zona, Integer> colCapacidad;

    private ZonaController zonaController = new ZonaController();

    @FXML
    public void initialize() {

        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getId()));

        colNombre.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getNombre()));

        colCapacidad.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(
                        data.getValue().getCapacidadMaxima()).asObject()
        );

        tablaZonas.setItems(zonaController.getZonas());
    }

    @FXML
    public void agregarZona() {

        String id = txtId.getText();
        String nombre = txtNombre.getText();
        String capText = txtCapacidad.getText();

        if (id.isEmpty() || nombre.isEmpty() || capText.isEmpty()) {
            mostrarAlerta("Todos los campos son obligatorios");
            return;
        }

        int capacidad = Integer.parseInt(capText);

        Zona z = new Zona(id, nombre, capacidad);
        zonaController.agregarZona(z);

        limpiarCampos();
    }

    @FXML
    public void eliminarZona() {

        Zona seleccionada = tablaZonas.getSelectionModel().getSelectedItem();

        if (seleccionada != null) {
            zonaController.eliminarZona(seleccionada);
        } else {
            mostrarAlerta("Selecciona una zona");
        }
    }

    @FXML
    public void limpiarCampos() {
        txtId.clear();
        txtNombre.clear();
        txtCapacidad.clear();
    }

    private void mostrarAlerta(String msg) {

        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setContentText(msg);
        alert.show();
    }
}