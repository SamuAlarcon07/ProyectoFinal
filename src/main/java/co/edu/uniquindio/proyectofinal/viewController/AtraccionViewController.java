package co.edu.uniquindio.proyectofinal.viewController;

import co.edu.uniquindio.proyectofinal.model.Atraccion;
import co.edu.uniquindio.proyectofinal.model.EstadoAtraccion;
import co.edu.uniquindio.proyectofinal.model.TipoAtraccion;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import javafx.scene.control.cell.PropertyValueFactory;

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
    private TableColumn<Atraccion, TipoAtraccion> colTipo;

    @FXML
    private TableColumn<Atraccion, EstadoAtraccion> colEstado;

    private ObservableList<Atraccion> listaAtracciones =
            FXCollections.observableArrayList();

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
                new PropertyValueFactory<>("capacidad")
        );

        colTipo.setCellValueFactory(
                new PropertyValueFactory<>("tipo")
        );

        colEstado.setCellValueFactory(
                new PropertyValueFactory<>("estado")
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

        listaAtracciones.add(atraccion);

        tableAtracciones.setItems(listaAtracciones);

        limpiarCampos();
    }

    @FXML
    void limpiarCampos(){

        txtNombre.clear();
        txtCapacidad.clear();
        txtEdadMinima.clear();

        cbTipo.setValue(null);
        cbEstado.setValue(null);
    }

}
