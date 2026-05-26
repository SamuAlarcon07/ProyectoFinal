package co.edu.uniquindio.proyectofinal.viewController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class LoginViewController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
    void ingresarSistema(ActionEvent event) {

        String usuario = txtUsuario.getText();
        String password = txtPassword.getText();

        if(usuario.equals("admin")
                && password.equals("123")){

            abrirVentana("/co/edu/uniquindio/proyectofinal/menu.fxml");

        }else{

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText(null);
            alert.setContentText(
                    "Credenciales incorrectas"
            );

            alert.show();
        }
    }

    private void abrirVentana(String nombreArchivo){

        try{

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(nombreArchivo)
            );

            Parent root = loader.load();

            Stage stage = new Stage();

            stage.setScene(new Scene(root));

            stage.show();

            Stage actual =
                    (Stage) txtUsuario.getScene().getWindow();

            actual.close();

        }catch (Exception e){

            e.printStackTrace();
        }
    }


}