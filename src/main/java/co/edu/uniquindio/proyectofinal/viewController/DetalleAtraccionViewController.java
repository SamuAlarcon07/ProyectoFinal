package co.edu.uniquindio.proyectofinal.viewController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class DetalleAtraccionViewController {

    @FXML
    void volver(ActionEvent event){

        try {

            Parent root = FXMLLoader.load(
                    getClass().getResource(
                            "/co/edu/uniquindio/proyectofinal/atraccionesCliente.fxml"
                    )
            );

            Stage stage = (Stage)((Node)event.getSource())
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }



}