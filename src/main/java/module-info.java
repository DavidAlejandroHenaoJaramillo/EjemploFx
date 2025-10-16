module com.example.ejemplofx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.ejemplofx to javafx.fxml;

    opens com.example.ejemplofx.controller to javafx.fxml;
    opens com.example.ejemplofx.model to javafx.base;
    exports com.example.ejemplofx;
    exports com.example.ejemplofx.controller;
}