module org.example.prueba {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.prueba to javafx.fxml;
    exports org.example.prueba;
    exports org.example.prueba.view;
    opens org.example.prueba.view to javafx.fxml;
    exports org.example.prueba.controller;
    opens org.example.prueba.controller to javafx.fxml;
}