package co.edu.uniquindio.proyectofinal.viewController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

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

            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setHeaderText(null);
            alert.setContentText(
                    "Bienvenido a TECH PARK UQ"
            );

            alert.show();

        }else{

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText(null);
            alert.setContentText(
                    "Credenciales incorrectas"
            );

            alert.show();
        }
    }
}