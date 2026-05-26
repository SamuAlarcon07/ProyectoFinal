package co.edu.uniquindio.proyectofinal.viewController;

import co.edu.uniquindio.proyectofinal.controller.AtraccionController;

import co.edu.uniquindio.proyectofinal.model.Atraccion;
import co.edu.uniquindio.proyectofinal.model.EstadoAtraccion;
import co.edu.uniquindio.proyectofinal.model.TipoAtraccion;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class AtraccionViewController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtCapacidad;

    @FXML
    private TextField txtEdadMinima;

    @FXML
    private ComboBox<TipoAtraccion> cbTipo;

    @FXML
    private ComboBox<EstadoAtraccion> cbEstado;

    @FXML
    private TableView<Atraccion> tableAtracciones;

    @FXML
    private TableColumn<Atraccion, String> colNombre;

    @FXML
    private TableColumn<Atraccion, Integer> colCapacidad;

    @FXML
    private TableColumn<Atraccion, String> colTipo;

    @FXML
    private TableColumn<Atraccion, String> colEstado;

    private AtraccionController atraccionController =
            new AtraccionController();

    private Atraccion atraccionSeleccionada;

    @FXML
    public void initialize(){

        cbTipo.getItems().addAll(
                TipoAtraccion.values()
        );

        cbEstado.getItems().addAll(
                EstadoAtraccion.values()
        );

        colNombre.setCellValueFactory(
                new PropertyValueFactory<>("nombre")
        );

        colCapacidad.setCellValueFactory(
                new PropertyValueFactory<>("capacidadMaxima")
        );

        colTipo.setCellValueFactory(
                new PropertyValueFactory<>("tipo")
        );

        colEstado.setCellValueFactory(
                new PropertyValueFactory<>("estado")
        );

        tableAtracciones.setItems(
                atraccionController.getListaAtracciones()
        );

        seleccionarAtraccion();

        System.out.println("TABLA CONFIGURADA");
    }

    private void seleccionarAtraccion(){

        tableAtracciones
                .getSelectionModel()
                .selectedItemProperty()
                .addListener(

                        (observable, oldValue, newValue) -> {

                            atraccionSeleccionada = newValue;

                            if(newValue != null){

                                txtNombre.setText(
                                        newValue.getNombre()
                                );

                                txtCapacidad.setText(
                                        String.valueOf(
                                                newValue.getCapacidadMaxima()
                                        )
                                );

                                txtEdadMinima.setText(
                                        String.valueOf(
                                                newValue.getEdadMinima()
                                        )
                                );

                                cbTipo.setValue(
                                        newValue.getTipo()
                                );

                                cbEstado.setValue(
                                        newValue.getEstado()
                                );
                            }
                        }
                );
    }


    @FXML
    void agregarAtraccion(){

        Atraccion atraccion = new Atraccion(
                txtNombre.getText(),
                Integer.parseInt(txtCapacidad.getText()),
                Integer.parseInt(txtEdadMinima.getText()),
                cbTipo.getValue(),
                cbEstado.getValue()
        );

        atraccionController.agregarAtraccion(
                atraccion
        );
    }

    @FXML
    void limpiarCampos(){

        txtNombre.clear();
        txtCapacidad.clear();
        txtEdadMinima.clear();

        cbTipo.setValue(null);
        cbEstado.setValue(null);

        atraccionSeleccionada = null;

        tableAtracciones.getSelectionModel().clearSelection();
    }
    @FXML
    void editarAtraccion(){

        if(atraccionSeleccionada != null){

            atraccionSeleccionada.setNombre(
                    txtNombre.getText()
            );

            atraccionSeleccionada.setCapacidadMaxima(
                    Integer.parseInt(
                            txtCapacidad.getText()
                    )
            );

            atraccionSeleccionada.setEdadMinima(
                    Integer.parseInt(
                            txtEdadMinima.getText()
                    )
            );

            atraccionSeleccionada.setTipo(
                    cbTipo.getValue()
            );

            atraccionSeleccionada.setEstado(
                    cbEstado.getValue()
            );

            tableAtracciones.refresh();

            limpiarCampos();


        }


    }

    @FXML
    void eliminarAtraccion(){

        if(atraccionSeleccionada != null){

            atraccionController.eliminarAtraccion(
                    atraccionSeleccionada
            );
        }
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
