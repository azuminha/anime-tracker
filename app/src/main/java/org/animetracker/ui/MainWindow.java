package org.animetracker.ui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainWindow {
    public void show(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/ui/main.fxml")
            );
            Scene scene = new Scene(loader.load(), 1200, 800);

            scene.getStylesheets().add(
                getClass().getResource("/ui/main.css").toExternalForm()
            );

            stage.setTitle("Anime Tracker");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
