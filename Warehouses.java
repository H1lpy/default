package ru.demo.pm02_3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Warehouses extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Warehouses.class.getResource("warehouse-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 593, 374);
        stage.setTitle("Warehouse");
        stage.setScene(scene);
        stage.show();
    }
}
