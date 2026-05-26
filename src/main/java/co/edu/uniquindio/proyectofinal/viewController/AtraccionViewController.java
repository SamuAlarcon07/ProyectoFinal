package co.edu.uniquindio.proyectofinal.viewController;

import co.edu.uniquindio.proyectofinal.controller.AtraccionController;
import co.edu.uniquindio.proyectofinal.controller.VisitanteController;
import co.edu.uniquindio.proyectofinal.model.*;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class AtraccionViewController {

    // ================= FORM =================

    @FXML private TextField txtNombre;
    @FXML private TextField txtCapacidad;
    @FXML private TextField txtEdadMinima;
    @FXML private TextField txtAlturaMinima;
    @FXML private TextField txtCostoAdicional;

    @FXML private ComboBox<TipoAtraccion> cbTipo;
    @FXML private ComboBox<EstadoAtraccion> cbEstado;
    @FXML private ComboBox<Zona> cbZona;

    // ================= VALIDACIÓN =================

    @FXML private ComboBox<Visitante> cbVisitantes;
    @FXML private Label lblResultado;

    // ================= COLA VIRTUAL =================

    @FXML private Label lblCola;

    // ================= TABLA =================

    @FXML private TableView<Atraccion> tableAtracciones;

    @FXML private TableColumn<Atraccion, String> colNombre;
    @FXML private TableColumn<Atraccion, Integer> colCapacidad;
    @FXML private TableColumn<Atraccion, String> colTipo;
    @FXML private TableColumn<Atraccion, String> colEstado;
    @FXML private TableColumn<Atraccion, String> colZona;

    // ================= CONTROLLERS =================

    private final AtraccionController atraccionController =
            new AtraccionController();

    private final VisitanteController visitanteController =
            new VisitanteController();

    private Atraccion atraccionSeleccionada;

    // ================= ZONAS =================

    private final ObservableList<Zona> zonas =
            FXCollections.observableArrayList(

                    new Zona(
                            "INF",
                            "Zona Infantil",
                            300
                    ),

                    new Zona(
                            "ACU",
                            "Zona Acuática",
                            400
                    ),

                    new Zona(
                            "EXT",
                            "Zona Extrema",
                            200
                    ),

                    new Zona(
                            "FAM",
                            "Zona Familiar",
                            500
                    )
            );

    // ================= INITIALIZE =================

    @FXML
    public void initialize() {

        // COMBOBOX
        cbTipo.getItems().addAll(TipoAtraccion.values());

        cbEstado.getItems().addAll(EstadoAtraccion.values());

        cbZona.setItems(zonas);

        cbVisitantes.setItems(
                visitanteController.getListaVisitantes()
        );

        // MOSTRAR NOMBRE BONITO EN ZONA
        cbZona.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Zona item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getNombre());
                }
            }
        });

        cbZona.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Zona item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText("Zona");
                } else {
                    setText(item.getNombre());
                }
            }
        });

        // MOSTRAR NOMBRE BONITO EN VISITANTES
        cbVisitantes.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Visitante item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getNombre());
                }
            }
        });

        cbVisitantesCola.setItems(
                visitanteController.getListaVisitantes()
        );

        cbVisitantes.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Visitante item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText("Seleccionar visitante");
                } else {
                    setText(item.getNombre());
                }
            }
        });

        // COLUMNAS TABLA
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

        // ZONA EN TABLA
        colZona.setCellValueFactory(cellData -> {

            Zona zona = cellData.getValue().getZona();

            if (zona != null) {
                return new javafx.beans.property.SimpleStringProperty(
                        zona.getNombre()
                );
            }

            return new javafx.beans.property.SimpleStringProperty(
                    "Sin zona"
            );
        });

        // TABLA
        tableAtracciones.setItems(
                atraccionController.getListaAtracciones()
        );

        seleccionarAtraccion();
    }

    // ================= SELECCIONAR =================

    private void seleccionarAtraccion() {

        tableAtracciones.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldVal, newValue) -> {

                    atraccionSeleccionada = newValue;

                    if (newValue != null) {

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

                        txtAlturaMinima.setText(
                                String.valueOf(
                                        newValue.getAlturaMinima()
                                )
                        );

                        txtCostoAdicional.setText(
                                String.valueOf(
                                        newValue.getCostoAdicional()
                                )
                        );

                        cbTipo.setValue(
                                newValue.getTipo()
                        );

                        cbEstado.setValue(
                                newValue.getEstado()
                        );

                        cbZona.setValue(
                                newValue.getZona()
                        );
                    }
                });
    }

    // ================= CRUD =================

    @FXML
    void agregarAtraccion() {

        try {

            Atraccion a = new Atraccion(
                    txtNombre.getText(),
                    Integer.parseInt(txtCapacidad.getText()),
                    Integer.parseInt(txtEdadMinima.getText()),
                    cbTipo.getValue(),
                    cbEstado.getValue()
            );

            a.setAlturaMinima(
                    Double.parseDouble(
                            txtAlturaMinima.getText()
                    )
            );

            a.setCostoAdicional(
                    Double.parseDouble(
                            txtCostoAdicional.getText()
                    )
            );

            a.setZona(
                    cbZona.getValue()
            );

            atraccionController.agregarAtraccion(a);

            limpiarCampos();

        } catch (Exception e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText(
                    "Completa correctamente los campos"
            );

            alert.showAndWait();
        }
    }

    @FXML
    void editarAtraccion() {

        if (atraccionSeleccionada != null) {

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

            atraccionSeleccionada.setAlturaMinima(
                    Double.parseDouble(
                            txtAlturaMinima.getText()
                    )
            );

            atraccionSeleccionada.setCostoAdicional(
                    Double.parseDouble(
                            txtCostoAdicional.getText()
                    )
            );

            atraccionSeleccionada.setTipo(
                    cbTipo.getValue()
            );

            atraccionSeleccionada.setEstado(
                    cbEstado.getValue()
            );

            atraccionSeleccionada.setZona(
                    cbZona.getValue()
            );

            tableAtracciones.refresh();
        }
    }

    @FXML
    void eliminarAtraccion() {

        if (atraccionSeleccionada != null) {

            atraccionController.eliminarAtraccion(
                    atraccionSeleccionada
            );
        }
    }

    @FXML
    void limpiarCampos() {

        txtNombre.clear();
        txtCapacidad.clear();
        txtEdadMinima.clear();
        txtAlturaMinima.clear();
        txtCostoAdicional.clear();

        cbTipo.setValue(null);
        cbEstado.setValue(null);
        cbZona.setValue(null);

        tableAtracciones.getSelectionModel().clearSelection();

        atraccionSeleccionada = null;
    }

    // ================= VALIDAR ACCESO =================

    @FXML
    void validarAcceso() {

        Atraccion atraccion =
                tableAtracciones.getSelectionModel()
                        .getSelectedItem();

        Visitante visitante =
                cbVisitantes.getValue();

        if (atraccion == null || visitante == null) {

            lblResultado.setStyle(
                    "-fx-text-fill: orange;" +
                            "-fx-font-size: 15px;" +
                            "-fx-font-weight: bold;"
            );

            lblResultado.setText(
                    "⚠️ Selecciona atracción y visitante"
            );

            return;
        }

        boolean permitido =
                atraccion.puedeAcceder(visitante);

        if (permitido) {

            lblResultado.setStyle(
                    "-fx-text-fill: #00E676;" +
                            "-fx-font-size: 15px;" +
                            "-fx-font-weight: bold;"
            );

            lblResultado.setText(
                    "✅ Acceso permitido"
            );

        } else {

            lblResultado.setStyle(
                    "-fx-text-fill: #FF5252;" +
                            "-fx-font-size: 15px;" +
                            "-fx-font-weight: bold;"
            );

            lblResultado.setText(
                    "❌ Acceso denegado"
            );
        }
    }

    // ================= COLA VIRTUAL =================

    @FXML
    void ingresarCola() {

        Atraccion atraccion =
                tableAtracciones.getSelectionModel()
                        .getSelectedItem();

        Visitante visitante = cbVisitantesCola.getValue();

        if (atraccion == null || visitante == null) {

            lblCola.setText(
                    "⚠️ Selecciona atracción y visitante"
            );

            return;
        }

        boolean agregado =
                atraccion.agregarACola(visitante);

        if (agregado) {

            lblCola.setStyle(
                    "-fx-text-fill: #00E676;" +
                            "-fx-font-weight: bold;"
            );

            lblCola.setText(
                    "✅ " + visitante.getNombre()
                            + " entró a la cola. Espera: "
                            + atraccion.getTiempoEspera()
                            + " min"
            );

        } else {

            lblCola.setStyle(
                    "-fx-text-fill: #FF5252;" +
                            "-fx-font-weight: bold;"
            );

            lblCola.setText(
                    "❌ No cumple restricciones"
            );
        }
    }

    @FXML
    private ComboBox<Visitante> cbVisitantesCola;

    @FXML
    void llamarSiguiente() {

        Atraccion atraccion =
                tableAtracciones.getSelectionModel()
                        .getSelectedItem();

        if (atraccion == null) {

            lblCola.setText(
                    "⚠️ Selecciona una atracción"
            );

            return;
        }

        Visitante siguiente =
                atraccion.llamarSiguiente();

        if (siguiente == null) {

            lblCola.setText(
                    "No hay visitantes en cola"
            );

        } else {

            lblCola.setStyle(
                    "-fx-text-fill: #00E676;" +
                            "-fx-font-weight: bold;"
            );

            lblCola.setText(
                    "🎢 Turno de: "
                            + siguiente.getNombre()
            );
        }
    }

    // ================= SIDEBAR =================

    @FXML
    void abrirMenu(ActionEvent e) {
        cambiar(e,
                "/co/edu/uniquindio/proyectofinal/menu.fxml");
    }

    @FXML
    void abrirVisitantes(ActionEvent e) {
        cambiar(e,
                "/co/edu/uniquindio/proyectofinal/visitantes.fxml");
    }

    @FXML
    void abrirTickets(ActionEvent e) {
        cambiar(e,
                "/co/edu/uniquindio/proyectofinal/tickets.fxml");
    }

    @FXML
    void abrirReportes(ActionEvent e) {
        cambiar(e,
                "/co/edu/uniquindio/proyectofinal/reportes.fxml");
    }

    @FXML
    void cerrarSesion(ActionEvent e) {
        cambiar(e,
                "/co/edu/uniquindio/proyectofinal/login.fxml");
    }

    // ================= CAMBIO VENTANA =================

    private void cambiar(ActionEvent e, String fxml) {

        try {

            Parent root = FXMLLoader.load(
                    getClass().getResource(fxml)
            );

            Stage stage =
                    (Stage) ((Node) e.getSource())
                            .getScene()
                            .getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}