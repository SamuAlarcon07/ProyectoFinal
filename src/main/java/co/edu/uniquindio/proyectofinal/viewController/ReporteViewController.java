package co.edu.uniquindio.proyectofinal.viewController;

import co.edu.uniquindio.proyectofinal.controller.ReporteController;

import co.edu.uniquindio.proyectofinal.model.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReporteViewController {

    // Labels
    @FXML private Label lblTotalVisitantes;
    @FXML private Label lblTotalTickets;
    @FXML private Label lblIngresos;
    @FXML private Label lblGeneral;
    @FXML private Label lblFastPass;
    @FXML private Label lblFamiliar;

    private final ReporteController reporteController =
            new ReporteController();

    @FXML
    public void initialize() {
        actualizar();
    }


    @FXML
    public void actualizar() {

        lblTotalVisitantes.setText(
                "Total visitantes: " +
                        reporteController.obtenerTotalVisitantes()
        );

        lblTotalTickets.setText(
                "Total tickets: " +
                        reporteController.obtenerTotalTickets()
        );

        lblIngresos.setText(
                "Ingresos totales: $" +
                        reporteController.obtenerIngresosTotales()
        );

        lblGeneral.setText(
                "Tickets General: " +
                        reporteController.obtenerCantidadGeneral()
        );

        lblFastPass.setText(
                "Tickets FastPass: " +
                        reporteController.obtenerCantidadFastPass()
        );

        lblFamiliar.setText(
                "Tickets Familiar: " +
                        reporteController.obtenerCantidadFamiliar()
        );
    }

    // NAVIGACIÓN (igual que los otros controllers)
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
