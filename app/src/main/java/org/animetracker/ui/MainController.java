package org.animetracker.ui;

import org.animetracker.config.Settings;
import org.animetracker.events.AnimeEvent;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

public class MainController {

    @FXML
    private Label currentAnimeLabel;

    @FXML
    private TableView<?> historyTable;

    @FXML
    private Label statusLabel;

    String anime =  "Escaneando ...";
    @FXML
    private void onScanClicked() {
        Settings settings = new Settings();
        System.out.println(settings.queue.getQueue());
        if(settings.queue.size() > 0) {
            AnimeEvent event = settings.queue.front();
            if (!event.getPath().isEmpty()){
                anime = event.getPath().toString();
            }
        }
        statusLabel.setText(anime);
    }
}