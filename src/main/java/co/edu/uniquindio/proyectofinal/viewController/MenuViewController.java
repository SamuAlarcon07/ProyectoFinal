package co.edu.uniquindio.proyectofinal.viewController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuViewController {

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
}