package co.edu.uniquindio.proyectofinal.viewController;

import co.edu.uniquindio.proyectofinal.model.TicketComprado;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

import java.time.LocalDate;

public class MisTicketsViewController {

    @FXML private TableView<TicketComprado> tablaMisTickets;
    @FXML private TableColumn<TicketComprado, String> colTipo;
    @FXML private TableColumn<TicketComprado, Integer> colCantidad;
    @FXML private TableColumn<TicketComprado, Integer> colTotal;
    @FXML private TableColumn<TicketComprado, String> colMetodo;
    @FXML private TableColumn<TicketComprado, String> colFecha;

    private final ObservableList<TicketComprado> lista = FXCollections.observableArrayList();

    // =========================
    // INIT
    // =========================
    @FXML
    public void initialize() {

        colTipo.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTipo()));

        colCantidad.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getCantidad()).asObject());

        colTotal.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getTotal()).asObject());

        colMetodo.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getMetodoPago()));

        colFecha.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getFecha()));

        tablaMisTickets.setItems(lista);

        lista.add(new TicketComprado(
                "VIP",
                2,
                240000,
                "Nequi",
                LocalDate.now().toString()
        ));
    }

    // =========================
    // ACCIONES TABLA
    // =========================
    @FXML
    public void eliminarTicket(ActionEvent event) {

        TicketComprado seleccionado = tablaMisTickets.getSelectionModel().getSelectedItem();

        if (seleccionado != null) {
            lista.remove(seleccionado);
        }
    }

    @FXML
    public void descargarTicket(ActionEvent event) {

        TicketComprado seleccionado = tablaMisTickets.getSelectionModel().getSelectedItem();

        if (seleccionado != null) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Descarga");
            alert.setHeaderText(null);
            alert.setContentText("📄 Ticket generado correctamente (simulado)");
            alert.showAndWait();
        }
    }

    // =========================
    // NAVEGACIÓN (UNIFICADA)
    // =========================
    private void navegar(String fxml, ActionEvent event) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // SIDEBAR
    // =========================

    @FXML
    public void volverMenu(ActionEvent event) {
        navegar("/co/edu/uniquindio/proyectofinal/menuCliente.fxml", event);
    }

    @FXML
    public void abrirAtracciones(ActionEvent event) {
        navegar("/co/edu/uniquindio/proyectofinal/atraccionesCliente.fxml", event);
    }

    @FXML
    public void abrirTickets(ActionEvent event) {
        navegar("/co/edu/uniquindio/proyectofinal/ticketsCliente.fxml", event);
    }

    @FXML
    public void abrirPerfil(ActionEvent event) {
        navegar("/co/edu/uniquindio/proyectofinal/perfilCliente.fxml", event);
    }

    @FXML
    public void cerrarSesion(ActionEvent event) {
        navegar("/co/edu/uniquindio/proyectofinal/login.fxml", event);
    }

    @FXML
    public void abrirMapa(ActionEvent event) {
        navegar("/co/edu/uniquindio/proyectofinal/mapa.fxml", event);
    }
}