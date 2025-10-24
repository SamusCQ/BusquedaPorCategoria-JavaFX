package com.example.busquedaporcategoria;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.text.Normalizer;
import java.util.LinkedHashMap;
import java.util.Map;

public class BusquedaPorPalabraController {

    @FXML private ComboBox<String> cbCategoria;
    @FXML private TextField txtPalabra;
    @FXML private ListView<String> listView;
    @FXML private Label lblResultado;

    private final Map<String, ObservableList<String>> data = new LinkedHashMap<>();

    @FXML
    private void initialize() {

        data.put("Animales", FXCollections.observableArrayList(
                "perro", "gato", "elefante", "león", "águila", "ratón"));
        data.put("Colores", FXCollections.observableArrayList(
                "rojo", "azul", "verde", "amarillo", "marrón", "gris"));
        data.put("Videojuegos", FXCollections.observableArrayList(
                "lol","overwatch","valorant","Rainbow Six"));

        // Cargar categorías en el combo
        cbCategoria.getItems().addAll(data.keySet());
        cbCategoria.getSelectionModel().selectFirst();

        // Mostrar la lista de la primera categoría
        listView.setItems(data.get(cbCategoria.getValue()));

        // Cambiar la lista cuando el usuario cambia la categoría
        cbCategoria.valueProperty().addListener((obs, oldV, newV) -> {
            if (newV != null) {
                listView.setItems(data.get(newV));
                lblResultado.setText("");
                listView.getSelectionModel().clearSelection();
            }
        });
    }

    @FXML
    private void onBuscar() {
        String categoria = cbCategoria.getValue();
        if (categoria == null) return;

        String query = normalizar(txtPalabra.getText().trim());
        if (query.isEmpty()) {
            lblResultado.setText("Escribe una palabra.");
            lblResultado.setStyle("-fx-text-fill: #B00020; -fx-font-weight: bold;");
            return;
        }

        ObservableList<String> items = data.get(categoria);
        int idx = -1;
        for (int i = 0; i < items.size(); i++) {
            if (normalizar(items.get(i)).equalsIgnoreCase(query)) {
                idx = i; break;
            }
        }

        if (idx >= 0) {
            listView.getSelectionModel().select(idx);
            listView.scrollTo(idx);
            lblResultado.setText("La palabra si existe en \"" + categoria + "\".");
            lblResultado.setStyle("-fx-text-fill: #177245; -fx-font-weight: bold;");
        } else {
            listView.getSelectionModel().clearSelection();
            lblResultado.setText("La palabra no existe en \"" + categoria + "\".");
            lblResultado.setStyle("-fx-text-fill: #B00020; -fx-font-weight: bold;");
        }
    }

    @FXML
    private void onLimpiar() {
        txtPalabra.clear();
        listView.getSelectionModel().clearSelection();
        lblResultado.setText("");
        txtPalabra.requestFocus();
    }

    // Normaliza (quita acentos y pasa a minúsculas) para comparar
    private static String normalizar(String s) {
        return Normalizer.normalize(s == null ? "" : s, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "")
                .toLowerCase();
    }
}