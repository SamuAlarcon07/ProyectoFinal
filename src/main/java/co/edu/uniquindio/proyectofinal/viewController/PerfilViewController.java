package co.edu.uniquindio.proyectofinal.viewController;

import co.edu.uniquindio.proyectofinal.model.Sesion;
import co.edu.uniquindio.proyectofinal.model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;

public class PerfilViewController {

    @FXML private Label lblNombre;
    @FXML private Label lblCorreo;
    @FXML private Label lblTipo;

    @FXML
    public void initialize() {

        Usuario u = Sesion.getUsuarioActual();

        if (u != null) {
            lblNombre.setText(u.getNombre());
            lblCorreo.setText(u.getCorreo());
            lblTipo.setText(u.getRol().toString());
        }
    }

    // 🔥 NAVIGATION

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
    public void cerrarSesion(ActionEvent event) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sesión cerrada");
        alert.setHeaderText(null);
        alert.setContentText("Has cerrado sesión correctamente.");
        alert.showAndWait();

        abrirVentana("/co/edu/uniquindio/proyectofinal/login.fxml");
    }

    // 🔁 CAMBIO DE VENTANA
    private void abrirVentana(String fxml){

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

            Stage actual = (Stage) lblNombre.getScene().getWindow();
            actual.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void editarPerfil(ActionEvent event) {

        Usuario u = Sesion.getUsuarioActual();

        if (u == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("No hay usuario en sesión");
            alert.show();
            return;
        }

        TextInputDialog nombreDialog = new TextInputDialog(u.getNombre());
        nombreDialog.setTitle("Editar perfil");
        nombreDialog.setHeaderText("Actualizar nombre");
        nombreDialog.setContentText("Nuevo nombre:");

        String nuevoNombre = nombreDialog.showAndWait().orElse(null);

        if (nuevoNombre != null && !nuevoNombre.isBlank()) {
            u.setNombre(nuevoNombre);
            lblNombre.setText(nuevoNombre);
        }

        TextInputDialog correoDialog = new TextInputDialog(u.getCorreo());
        correoDialog.setTitle("Editar perfil");
        correoDialog.setHeaderText("Actualizar correo");
        correoDialog.setContentText("Nuevo correo:");

        String nuevoCorreo = correoDialog.showAndWait().orElse(null);

        if (nuevoCorreo != null && !nuevoCorreo.isBlank()) {
            u.setCorreo(nuevoCorreo);
            lblCorreo.setText(nuevoCorreo);
        }

        Alert ok = new Alert(Alert.AlertType.INFORMATION);
        ok.setTitle("Perfil actualizado");
        ok.setContentText("Los datos se actualizaron correctamente");
        ok.show();
    }

    @FXML
    public void cambiarContrasena(ActionEvent event) {

        Usuario u = Sesion.getUsuarioActual();

        if (u == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("No hay usuario en sesión");
            alert.show();
            return;
        }

        // pedir contraseña actual
        TextInputDialog actualDialog = new TextInputDialog();
        actualDialog.setTitle("Cambiar contraseña");
        actualDialog.setHeaderText("Verificación");
        actualDialog.setContentText("Contraseña actual:");

        String actual = actualDialog.showAndWait().orElse(null);

        if (actual == null || !actual.equals(u.getPassword())) {
            Alert error = new Alert(Alert.AlertType.ERROR);
            error.setTitle("Error");
            error.setContentText("Contraseña actual incorrecta");
            error.show();
            return;
        }

        // nueva contraseña
        TextInputDialog nuevaDialog = new TextInputDialog();
        nuevaDialog.setTitle("Cambiar contraseña");
        nuevaDialog.setHeaderText("Nueva contraseña");
        nuevaDialog.setContentText("Escribe la nueva contraseña:");

        String nueva = nuevaDialog.showAndWait().orElse(null);

        if (nueva == null || nueva.isBlank()) {
            return;
        }

        // confirmación
        TextInputDialog confirmDialog = new TextInputDialog();
        confirmDialog.setTitle("Confirmar contraseña");
        confirmDialog.setHeaderText("Confirma la nueva contraseña");
        confirmDialog.setContentText("Repite la contraseña:");

        String confirm = confirmDialog.showAndWait().orElse(null);

        if (confirm == null || !confirm.equals(nueva)) {
            Alert error = new Alert(Alert.AlertType.ERROR);
            error.setTitle("Error");
            error.setContentText("Las contraseñas no coinciden");
            error.show();
            return;
        }

        // actualizar
        u.setPassword(nueva);

        Alert ok = new Alert(Alert.AlertType.INFORMATION);
        ok.setTitle("Éxito");
        ok.setContentText("Contraseña actualizada correctamente");
        ok.show();
    }

    @FXML
    public void abrirMapa(ActionEvent event) {
        abrirVentana("/co/edu/uniquindio/proyectofinal/mapa.fxml");
    }
}