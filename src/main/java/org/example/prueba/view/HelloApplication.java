    package org.example.prueba.view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/fxml/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Lista de la compra");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.sizeToScene();
        stage.centerOnScreen();
        stage.getIcons().add( new Image(getClass().getResourceAsStream("/imagenes/listaCompra.png")));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}