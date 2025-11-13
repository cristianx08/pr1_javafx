module co.edu.uniquindio.universidadfx.universidadapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens co.edu.uniquindio.universidadfx.universidadapp to javafx.fxml;
    exports co.edu.uniquindio.universidadfx.universidadapp;
}