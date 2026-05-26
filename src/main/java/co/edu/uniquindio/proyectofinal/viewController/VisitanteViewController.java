package co.edu.uniquindio.proyectofinal.viewController;

import co.edu.uniquindio.proyectofinal.controller.VisitanteController;

import co.edu.uniquindio.proyectofinal.model.Visitante;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class VisitanteViewController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtDocumento;

    @FXML
    private TextField txtEdad;

    @FXML
    private TextField txtEstatura;

    @FXML
    private TextField txtSaldo;

    @FXML
    private TableView<Visitante> tableVisitantes;

    @FXML
    private TableColumn<Visitante, String> colNombre;

    @FXML
    private TableColumn<Visitante, String> colDocumento;

    @FXML
    private TableColumn<Visitante, Integer> colEdad;

    @FXML
    private TableColumn<Visitante, Double> colEstatura;

    private VisitanteController visitanteController =
            new VisitanteController();

    private Visitante visitanteSeleccionado;

    @FXML
    public void initialize(){

        colNombre.setCellValueFactory(
                cellData ->
                        new SimpleStringProperty(
                                cellData.getValue().getNombre()
                        )
        );

        colDocumento.setCellValueFactory(
                cellData ->
                        new SimpleStringProperty(
                                cellData.getValue().getDocumento()
                        )
        );

        colEdad.setCellValueFactory(
                cellData ->
                        new SimpleIntegerProperty(
                                cellData.getValue().getEdad()
                        ).asObject()
        );

        colEstatura.setCellValueFactory(
                cellData ->
                        new SimpleDoubleProperty(
                                cellData.getValue().getEstatura()
                        ).asObject()
        );

        tableVisitantes.setItems(
                visitanteController.getListaVisitantes()
        );

        seleccionarVisitante();
    }

    @FXML
    void agregarVisitante(){

        try{

            Visitante visitante = new Visitante(

                    txtNombre.getText(),

                    txtDocumento.getText(),

                    Integer.parseInt(
                            txtEdad.getText()
                    ),

                    Double.parseDouble(
                            txtEstatura.getText()
                    ),

                    Double.parseDouble(
                            txtSaldo.getText()
                    )
            );

            visitanteController.agregarVisitante(
                    visitante
            );

            limpiarCampos();

        }catch (Exception e){

            mostrarMensaje(
                    "Error",
                    "Datos inválidos"
            );
        }
    }

    @FXML
    void editarVisitante(){

        if(visitanteSeleccionado != null){

            visitanteSeleccionado.setNombre(
                    txtNombre.getText()
            );

            visitanteSeleccionado.setDocumento(
                    txtDocumento.getText()
            );

            visitanteSeleccionado.setEdad(
                    Integer.parseInt(
                            txtEdad.getText()
                    )
            );

            visitanteSeleccionado.setEstatura(
                    Double.parseDouble(
                            txtEstatura.getText()
                    )
            );

            visitanteSeleccionado.setSaldoVirtual(
                    Double.parseDouble(
                            txtSaldo.getText()
                    )
            );

            tableVisitantes.refresh();

            limpiarCampos();
        }
    }

    @FXML
    void eliminarVisitante(){

        if(visitanteSeleccionado != null){

            visitanteController.eliminarVisitante(
                    visitanteSeleccionado
            );

            limpiarCampos();
        }
    }

    @FXML
    void limpiarCampos(){

        txtNombre.clear();
        txtDocumento.clear();
        txtEdad.clear();
        txtEstatura.clear();
        txtSaldo.clear();

        visitanteSeleccionado = null;
    }

    private void seleccionarVisitante(){

        tableVisitantes
                .getSelectionModel()
                .selectedItemProperty()
                .addListener(

                        (observable, oldValue, newValue) -> {

                            visitanteSeleccionado = newValue;

                            if(newValue != null){

                                txtNombre.setText(
                                        newValue.getNombre()
                                );

                                txtDocumento.setText(
                                        newValue.getDocumento()
                                );

                                txtEdad.setText(
                                        String.valueOf(
                                                newValue.getEdad()
                                        )
                                );

                                txtEstatura.setText(
                                        String.valueOf(
                                                newValue.getEstatura()
                                        )
                                );

                                txtSaldo.setText(
                                        String.valueOf(
                                                newValue.getSaldoVirtual()
                                        )
                                );
                            }
                        }
                );
    }


    private void mostrarMensaje(
            String titulo,
            String contenido
    ){

        Alert alert = new Alert(
                Alert.AlertType.INFORMATION
        );

        alert.setTitle(titulo);

        alert.setHeaderText(null);

        alert.setContentText(contenido);

        alert.showAndWait();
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
    void abrirTickets(ActionEvent event){

        try{

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/co/edu/uniquindio/proyectofinal/tickets.fxml"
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