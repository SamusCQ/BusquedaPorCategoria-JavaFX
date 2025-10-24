package com.example.busquedaporcategoria;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class BusquedaPorPalabraApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(BusquedaPorPalabraApplication.class.getResource("BusquedaPorPalabra-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 450);
        stage.setTitle("Buscar Palabras por Categoria");
        stage.setScene(scene);
        stage.show();
        stage.setResizable(false);
    }
}
