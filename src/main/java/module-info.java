module co.edu.uniquindio.proyectofinal {

    requires javafx.controls;
    requires javafx.fxml;

    opens co.edu.uniquindio.proyectofinal to javafx.fxml;
    opens co.edu.uniquindio.proyectofinal.viewController to javafx.fxml;

    opens co.edu.uniquindio.proyectofinal.model to javafx.base;

    exports co.edu.uniquindio.proyectofinal;
    exports co.edu.uniquindio.proyectofinal.viewController;
}