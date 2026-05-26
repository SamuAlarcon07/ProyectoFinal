package co.edu.uniquindio.proyectofinal.viewController;

import co.edu.uniquindio.proyectofinal.model.ItemCarrito;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class TicketClienteViewController {

    @FXML
    private ComboBox<String> comboPago;

    @FXML
    private TableView<ItemCarrito> tablaCarrito;

    @FXML
    private TableColumn<ItemCarrito, String> colTipo;

    @FXML
    private TableColumn<ItemCarrito, Integer> colCantidad;

    @FXML
    private TableColumn<ItemCarrito, Integer> colPrecio;

    @FXML
    private TableColumn<ItemCarrito, Integer> colTotal;

    @FXML
    private Label labelTotal;

    private final ObservableList<ItemCarrito> carrito = FXCollections.observableArrayList();

    // =========================
    // INIT
    // =========================
    @FXML
    public void initialize() {

        comboPago.getItems().addAll(
                "Tarjeta",
                "PSE",
                "Nequi",
                "Daviplata"
        );

        colTipo.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTipo())
        );

        colCantidad.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getCantidad()).asObject()
        );

        colPrecio.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getPrecioUnitario()).asObject()
        );

        colTotal.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getTotal()).asObject()
        );

        tablaCarrito.setItems(carrito);

        actualizarTotal();
    }

    // =========================
    // AGREGAR
    // =========================
    @FXML
    public void agregarBasico() {
        agregarAlCarrito("Básico", 50000);
    }

    @FXML
    public void agregarVIP() {
        agregarAlCarrito("VIP", 120000);
    }

    @FXML
    public void agregarFamiliar() {
        agregarAlCarrito("Familiar", 180000);
    }

    // =========================
    // LOGICA CARRITO
    // =========================
    private void agregarAlCarrito(String tipo, int precio) {

        for (ItemCarrito item : carrito) {
            if (item.getTipo().equals(tipo)) {
                item.setCantidad(item.getCantidad() + 1);
                tablaCarrito.refresh();
                actualizarTotal();
                return;
            }
        }

        carrito.add(new ItemCarrito(tipo, 1, precio));
        actualizarTotal();
    }

    // =========================
    // ELIMINAR
    // =========================
    @FXML
    public void eliminarSeleccionado() {

        ItemCarrito seleccionado = tablaCarrito.getSelectionModel().getSelectedItem();

        if (seleccionado != null) {
            carrito.remove(seleccionado);
            actualizarTotal();
        }
    }

    // =========================
    // TOTAL
    // =========================
    private void actualizarTotal() {

        int total = carrito.stream()
                .mapToInt(ItemCarrito::getTotal)
                .sum();

        labelTotal.setText("Total: $" + total);
    }

    // =========================
    // CONFIRMAR COMPRA
    // =========================
    @FXML
    public void confirmarCompra() {

        if (carrito.isEmpty()) {
            mostrarAlerta("Carrito vacío", "Agrega tickets antes de comprar", Alert.AlertType.WARNING);
            return;
        }

        if (comboPago.getValue() == null) {
            mostrarAlerta("Método de pago", "Selecciona un método de pago", Alert.AlertType.WARNING);
            return;
        }

        mostrarAlerta(
                "Compra realizada",
                "🎉 Compra exitosa\n\n" +
                        "Tickets: " + carrito.size() + "\n" +
                        "Pago: " + comboPago.getValue() + "\n" +
                        "Total: $" + calcularTotal(),
                Alert.AlertType.INFORMATION
        );

        carrito.clear();
        actualizarTotal();
    }

    private int calcularTotal() {
        return carrito.stream()
                .mapToInt(ItemCarrito::getTotal)
                .sum();
    }

    private void mostrarAlerta(String titulo, String msg, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(titulo);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    public void volverMenu(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/menuCliente.fxml");
    }

    @FXML
    public void abrirAtracciones(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/atraccionesCliente.fxml");
    }

    @FXML
    public void abrirTickets(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/ticketsCliente.fxml");
    }

    @FXML
    public void abrirMisTickets(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/misTickets.fxml");
    }

    @FXML
    public void abrirPerfil(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/perfilCliente.fxml");
    }

    @FXML
    public void cerrarSesion(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/login.fxml");
    }

    private void abrirVentana(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

            Stage actual = (Stage) tablaCarrito.getScene().getWindow();
            actual.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirMapa(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/mapa.fxml");
    }
}