package co.edu.uniquindio.proyectofinal.viewController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class AtraccionClienteViewController {

    // =========================
    // NAVEGACIÓN SIDEBAR
    // =========================

    @FXML
    public void volverMenu(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/menuCliente.fxml", event);
    }

    @FXML
    public void cerrarSesion(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/login.fxml", event);
    }

    // =========================
    // DETALLES ATRACCIONES
    // =========================

    @FXML
    public void verMontanaRusa(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/detalleMontana.fxml", event);
    }

    @FXML
    public void verRioSalvaje(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/detalleRio.fxml", event);
    }

    @FXML
    public void verCasaTerror(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/detalleTerror.fxml", event);
    }

    @FXML
    public void verCarrusel(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/detalleCarrusel.fxml", event);
    }

    private void abrirVentana(String ruta, ActionEvent event) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirTickets(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/ticketsCliente.fxml", event);
    }

    @FXML
    public void abrirMisTickets(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/misTickets.fxml", event);
    }

    @FXML
    public void abrirPerfil(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/perfilCliente.fxml", event);
    }

    @FXML
    public void abrirMapa(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/mapa.fxml", event);
    }
}