package org.example.prueba.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class HelloController {

    @FXML
    private TextField tfProducto;
    @FXML
    private ListView<String> listaProductos;
    @FXML
    private Label lblTotal;
    @FXML
    private ImageView imagen;

    // Lista en memoria para gestionar los productos
    private ObservableList<String> items = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Vincula la lista de memoria con el ListView visual
        listaProductos.setItems(items);
        actualizarContador();

        //Carga la imagen
        try {
            Image img = new Image(getClass().getResourceAsStream("/imagenes/listaCompra.png"));
            imagen.setImage(img);
        } catch (Exception e) {
            System.out.println("No se pudo cargar la imagen");
        }
    }

    @FXML
    void añadirProducto() {
        String nombre = tfProducto.getText().trim();

        // Validación para evitar vacíos o repetidos [cite: 32]
        if (nombre.isEmpty()) {
            mostrarAlerta("Error", "El campo está vacío.");
        } else if (items.contains(nombre)) {
            mostrarAlerta("Error", "El producto ya está en la lista.");
        } else {
            items.add(nombre); // Funcionalidad obligatoria [cite: 25]
            tfProducto.clear();
            actualizarContador();
        }
    }

    @FXML
    void eliminarProducto() {
        String seleccionado = listaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            items.remove(seleccionado); // Funcionalidad obligatoria [cite: 27]
            actualizarContador();
        } else {
            mostrarAlerta("Aviso", "Selecciona un producto para borrar.");
        }
    }

    @FXML
    void vaciarLista() {
        items.clear(); // Funcionalidad opcional [cite: 30]
        actualizarContador();
    }

    private void actualizarContador() {
        // Mostrar número total de productos [cite: 31]
        lblTotal.setText("Productos totales: " + items.size());
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}