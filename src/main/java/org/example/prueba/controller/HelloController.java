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

    // para gestionar los productos en memoria.
    private ObservableList<String> items = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Vincula los datos con la ListView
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

        // Validación para evitar vacíos o repetidos
        if (nombre.isEmpty()) {
            mostrarAlerta("Error", "El campo está vacío.");
        } else if (items.contains(nombre)) {
            mostrarAlerta("Error", "El producto ya está en la lista.");
        } else {
            items.add(nombre); // Funcionalidad obligatoria
            tfProducto.clear();
            actualizarContador();
        }
    }

    @FXML
    void eliminarProducto() {
        String seleccionado = listaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            items.remove(seleccionado); // Funcion eliminar
            actualizarContador();
        } else {
            mostrarAlerta("Aviso", "Selecciona un producto para borrar.");
        }
    }

    @FXML
    void vaciarLista() {
        items.clear(); // Funcion limpiar lista
        actualizarContador();
    }

    private void actualizarContador() {
        // Mostrar número total de productos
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