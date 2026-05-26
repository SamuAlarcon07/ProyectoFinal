package co.edu.uniquindio.proyectofinal.viewController;

import co.edu.uniquindio.proyectofinal.controller.TicketController;

import co.edu.uniquindio.proyectofinal.model.*;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class TicketViewController {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtPersonas;
    @FXML private ComboBox<String> cmbTipo;

    @FXML private TableView<Ticket> tableTickets;

    @FXML private TableColumn<Ticket, String> colCodigo;
    @FXML private TableColumn<Ticket, Double> colPrecio;
    @FXML private TableColumn<Ticket, String> colTipo;

    private final TicketController ticketController =
            new TicketController();

    private Ticket ticketSeleccionado;

    @FXML
    public void initialize() {

        cmbTipo.getItems().addAll(
                "General",
                "FastPass",
                "Familiar"
        );

        colCodigo.setCellValueFactory(
                cellData -> new SimpleStringProperty(
                        cellData.getValue().getCodigo()
                )
        );

        colPrecio.setCellValueFactory(
                cellData -> new SimpleDoubleProperty(
                        cellData.getValue().getPrecio()
                ).asObject()
        );

        colTipo.setCellValueFactory(
                cellData -> new SimpleStringProperty(
                        cellData.getValue().obtenerTipo()
                )
        );

        tableTickets.setItems(
                ticketController.obtenerTickets()
        );

        seleccionarTicket();

    }

    // ➕ AGREGAR
    @FXML
    void agregarTicket() {

        try {

            Ticket ticket = crearTicketDesdeFormulario();

            if (ticket != null) {
                ticketController.agregarTicket(ticket);
                limpiarCampos();
            }

        } catch (Exception e) {
            mostrarMensaje("Error", "Datos inválidos");
        }
    }

    // ✏️ EDITAR
    @FXML
    void editarTicket() {

        if (ticketSeleccionado != null) {

            Ticket nuevo = crearTicketDesdeFormulario();

            int index = ticketController
                    .obtenerTickets()
                    .indexOf(ticketSeleccionado);

            ticketController
                    .obtenerTickets()
                    .set(index, nuevo);

            tableTickets.refresh();

            limpiarCampos();
        }
    }

    // ❌ ELIMINAR
    @FXML
    void eliminarTicket() {

        if (ticketSeleccionado != null) {

            ticketController.eliminarTicket(ticketSeleccionado);
        }
    }

    // 🧹 LIMPIAR
    @FXML
    void limpiarCampos() {

        txtCodigo.clear();
        txtPrecio.clear();
        txtPersonas.clear();

        cmbTipo.getSelectionModel().clearSelection();

        txtPersonas.setVisible(false);
        txtPersonas.setManaged(false);

        ticketSeleccionado = null;
    }

    // 🧠 SELECCION
    private void seleccionarTicket() {

        tableTickets
                .getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldValue, newValue) -> {

                    ticketSeleccionado = newValue;

                    if (newValue != null) {

                        txtCodigo.setText(newValue.getCodigo());
                        txtPrecio.setText(String.valueOf(newValue.getPrecio()));
                        cmbTipo.setValue(newValue.obtenerTipo());

                        cambiarVisibilidad();

                        if (newValue instanceof TicketFamiliar) {

                            txtPersonas.setText(
                                    String.valueOf(
                                            ((TicketFamiliar) newValue).getNumeroPersonas()
                                    )
                            );

                        } else {
                            txtPersonas.clear();
                        }
                    }
                });
    }

    // 🔄 MOSTRAR U OCULTAR CAMPO
    @FXML
    void cambiarVisibilidad() {

        boolean esFamiliar = "Familiar".equals(cmbTipo.getValue());

        txtPersonas.setVisible(esFamiliar);
        txtPersonas.setManaged(esFamiliar);
    }

    // 🧱 CREAR TICKET
    private Ticket crearTicketDesdeFormulario() {

        String codigo = txtCodigo.getText();
        double precio = Double.parseDouble(txtPrecio.getText());
        String tipo = cmbTipo.getValue();

        switch (tipo) {

            case "General":
                return new TicketGeneral(codigo, precio);

            case "FastPass":
                return new TicketFastPass(codigo, precio);

            case "Familiar":
                int personas = Integer.parseInt(txtPersonas.getText());
                return new TicketFamiliar(codigo, precio, personas);
        }

        return null;
    }


    // ⚠️ MENSAJE
    private void mostrarMensaje(String titulo, String contenido) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(contenido);

        alert.showAndWait();
    }

    @FXML
    void cambiarTipo() {

        if (cmbTipo.getValue() == null) return;

        boolean esFamiliar = cmbTipo.getValue().equals("Familiar");

        txtPersonas.setVisible(esFamiliar);
        txtPersonas.setManaged(esFamiliar);
    }

    @FXML
    void abrirMenu(ActionEvent event){

        try{

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/co/edu/uniquindio/proyectofinal/menu.fxml"
                    )
            );

            Parent root = loader.load();

            Stage stage = new Stage();

            stage.setScene(new Scene(root));

            stage.show();

            Stage actual =
                    (Stage)((Node)event.getSource())
                            .getScene()
                            .getWindow();

            actual.close();

        }catch (Exception e){

            e.printStackTrace();
        }
    }

    @FXML
    void abrirAtracciones(ActionEvent event){

        try{

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/co/edu/uniquindio/proyectofinal/atracciones.fxml"
                    )
            );

            Parent root = loader.load();

            Stage stage = new Stage();

            stage.setScene(new Scene(root));

            stage.show();

            Stage actual =
                    (Stage)((Node)event.getSource())
                            .getScene()
                            .getWindow();

            actual.close();

        }catch (Exception e){

            e.printStackTrace();
        }
    }

    @FXML
    void abrirVisitantes(ActionEvent event){

        try{

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/co/edu/uniquindio/proyectofinal/visitantes.fxml"
                    )
            );

            Parent root = loader.load();

            Stage stage = new Stage();

            stage.setScene(new Scene(root));

            stage.show();

            Stage actual =
                    (Stage)((Node)event.getSource())
                            .getScene()
                            .getWindow();

            actual.close();

        }catch (Exception e){

            e.printStackTrace();
        }
    }

    @FXML
    void abrirReportes(ActionEvent event){

        try{

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/co/edu/uniquindio/proyectofinal/reportes.fxml"
                    )
            );

            Parent root = loader.load();

            Stage stage = new Stage();

            stage.setScene(new Scene(root));

            stage.show();

            Stage actual =
                    (Stage)((Node)event.getSource())
                            .getScene()
                            .getWindow();

            actual.close();

        }catch (Exception e){

            e.printStackTrace();
        }
    }

    @FXML
    public void cerrarSesion(ActionEvent event) {

        try {

            Parent root = FXMLLoader.load(
                    getClass().getResource("/co/edu/uniquindio/proyectofinal/login.fxml")
            );

            Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
                    .getScene()
                    .getWindow();

            Scene scene = new Scene(root);

            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}