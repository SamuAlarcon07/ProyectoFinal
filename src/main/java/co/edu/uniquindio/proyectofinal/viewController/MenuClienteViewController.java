package co.edu.uniquindio.proyectofinal.viewController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuClienteViewController {

    @FXML
    void abrirAtraccionesCliente(ActionEvent event) {

        abrirVentana(
                "/co/edu/uniquindio/proyectofinal/atraccionesCliente.fxml",
                event
        );
    }

    @FXML
    void abrirTicketsCliente(ActionEvent event) {

        abrirVentana(
                "/co/edu/uniquindio/proyectofinal/ticketsCliente.fxml",
                event
        );
    }

    @FXML
    void abrirMisTickets(ActionEvent event) {

        abrirVentana(
                "/co/edu/uniquindio/proyectofinal/misTickets.fxml",
                event
        );
    }

    @FXML
    void abrirPerfil(ActionEvent event) {

        abrirVentana(
                "/co/edu/uniquindio/proyectofinal/perfilCliente.fxml",
                event
        );
    }

    @FXML
    void cerrarSesion(ActionEvent event) {

        abrirVentana(
                "/co/edu/uniquindio/proyectofinal/login.fxml",
                event
        );
    }

    private void abrirVentana(
            String ruta,
            ActionEvent event
    ) {

        try {

            FXMLLoader loader =
                    new FXMLLoader(getClass().getResource(ruta));

            Parent root = loader.load();

            Stage stage = (Stage)
                    ((javafx.scene.Node) event.getSource())
                            .getScene()
                            .getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirMapa(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/mapa.fxml", event);
    }

    @FXML
    public void volverMenu(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/menuCliente.fxml", event);
    }
}