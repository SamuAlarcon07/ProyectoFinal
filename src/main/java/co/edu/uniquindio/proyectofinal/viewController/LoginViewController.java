package co.edu.uniquindio.proyectofinal.viewController;

import co.edu.uniquindio.proyectofinal.model.Rol;
import co.edu.uniquindio.proyectofinal.model.Sesion;
import co.edu.uniquindio.proyectofinal.model.Usuario;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

public class LoginViewController {

    // ================= LOGIN =================
    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtPassword;

    // ================= REGISTER =================
    @FXML private TextField txtNombre;
    @FXML private TextField txtUsuarioRegistro;
    @FXML private TextField txtCorreo;
    @FXML private PasswordField txtPasswordRegistro;
    @FXML private PasswordField txtConfirmarPassword;

    // 🔥 ESTE ES EL QUE TE FALTABA EN FXML
    @FXML private Label lblMensaje;

    // ================= UI =================
    @FXML private VBox cardLogin;
    @FXML private VBox loginPane;
    @FXML private VBox registerPane;
    @FXML private Label lblTitulo;
    @FXML private ImageView logoImage;

    // ================= USERS =================
    private final List<Usuario> usuarios = new ArrayList<>(List.of(
            new Usuario("admin", "123", "Administrador", "admin@uq.com", "000", Rol.ADMIN),
            new Usuario("cliente", "123", "Cliente", "cliente@uq.com", "111", Rol.VISITANTE)
    ));

    // ================= INIT =================
    @FXML
    public void initialize() {

        Image image = new Image(getClass().getResourceAsStream("/images/logo.png"));
        logoImage.setImage(image);

        animarEntrada();

        // 🔥 estado inicial
        loginPane.setVisible(true);
        loginPane.setManaged(true);

        registerPane.setVisible(false);
        registerPane.setManaged(false);
    }

    private void animarEntrada() {

        FadeTransition fade = new FadeTransition(Duration.millis(800), cardLogin);
        fade.setFromValue(0);
        fade.setToValue(1);

        ScaleTransition scale = new ScaleTransition(Duration.millis(800), cardLogin);
        scale.setFromX(0.9);
        scale.setFromY(0.9);
        scale.setToX(1);
        scale.setToY(1);

        fade.play();
        scale.play();
    }

    // ================= LOGIN =================
    @FXML
    void iniciarSesion(ActionEvent event) {

        Usuario encontrado = usuarios.stream()
                .filter(u -> u.getUsuario().equals(txtUsuario.getText())
                        && u.getPassword().equals(txtPassword.getText()))
                .findFirst()
                .orElse(null);

        if (encontrado != null) {

            Sesion.setUsuarioActual(encontrado);

            // 🔥 CORRECCIÓN CLAVE: comparar enum correctamente
            if (encontrado.getRol() == Rol.ADMIN) {

                abrirVentana("/co/edu/uniquindio/proyectofinal/menu.fxml");

            } else if (encontrado.getRol() == Rol.OPERADOR) {

                abrirVentana("/co/edu/uniquindio/proyectofinal/menuOperador.fxml");

            } else {

                abrirVentana("/co/edu/uniquindio/proyectofinal/menuCliente.fxml");
            }

        } else {
            lblMensaje.setText("❌ Credenciales incorrectas");
        }
    }

    // ================= REGISTER =================
    @FXML
    public void registrarUsuario(ActionEvent event) {

        String nombre = txtNombre.getText();
        String usuario = txtUsuarioRegistro.getText();
        String correo = txtCorreo.getText();
        String pass = txtPasswordRegistro.getText();
        String confirm = txtConfirmarPassword.getText();

        if (nombre.isEmpty() || usuario.isEmpty() || correo.isEmpty() || pass.isEmpty()) {
            lblMensaje.setText("⚠️ Completa todos los campos");
            return;
        }

        if (!pass.equals(confirm)) {
            lblMensaje.setText("⚠️ Las contraseñas no coinciden");
            return;
        }

        usuarios.add(new Usuario(usuario, pass, nombre, correo, "000", Rol.VISITANTE));

        lblMensaje.setText("✅ Usuario registrado correctamente");

        mostrarLogin();
    }

    // ================= SWITCH =================
    @FXML
    public void mostrarRegistro() {

        loginPane.setVisible(false);
        loginPane.setManaged(false);

        registerPane.setVisible(true);
        registerPane.setManaged(true);

        lblTitulo.setText("Crear cuenta");

        lblMensaje.setText(""); // limpiar mensajes
    }

    @FXML
    public void mostrarLogin() {

        loginPane.setVisible(true);
        loginPane.setManaged(true);

        registerPane.setVisible(false);
        registerPane.setManaged(false);

        lblTitulo.setText("Accede al sistema");

        lblMensaje.setText(""); // limpiar mensajes
    }

    // ================= NAV =================
    private void abrirVentana(String fxml) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

            Stage actual = (Stage) txtUsuario.getScene().getWindow();
            actual.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}