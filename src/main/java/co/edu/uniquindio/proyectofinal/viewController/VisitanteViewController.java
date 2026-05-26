package co.edu.uniquindio.proyectofinal.viewController;

import co.edu.uniquindio.proyectofinal.model.Visitante;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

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

    private final ObservableList<Visitante> listaVisitantes =
            FXCollections.observableArrayList();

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

        tableVisitantes.setItems(listaVisitantes);

        seleccionarVisitante();

        cargarVisitantesQuemados();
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

            listaVisitantes.add(visitante);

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

            listaVisitantes.remove(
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

    private void cargarVisitantesQuemados(){

        listaVisitantes.add(

                new Visitante(
                        "Samuel Alarcon",
                        "1092457996",
                        19,
                        1.75,
                        50000
                )
        );

        listaVisitantes.add(

                new Visitante(
                        "Laura Gomez",
                        "1094765884",
                        17,
                        1.62,
                        30000
                )
        );

        listaVisitantes.add(

                new Visitante(
                        "Carlos Ruiz",
                        "10947658833",
                        22,
                        1.80,
                        100000
                )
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
}