package org.animetracker.ui;

import java.net.URL;
import java.util.ResourceBundle;

import org.animetracker.config.Settings;
import org.animetracker.events.AnimeEvent;
import org.animetracker.model.ExtractData;
import org.animetracker.services.AnimeEventExtractor;
import org.animetracker.services.AnimeEventHandler;

import javafx.concurrent.ScheduledService;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TableView;
import javafx.util.Duration;

public class MainController implements Initializable{

    @FXML
    private Label currentAnimeLabel;

    @FXML
    private TableView<?> historyTable;

    @FXML
    private Label statusLabel;
    
    @FXML
    private ProgressBar progressBar;

    String anime =  "Escaneando ...";
    private ScheduledService<Void> service;

    @FXML
    private void onScanClicked() {
        // TODO: Deletar
        AnimeEventExtractor extractor = new AnimeEventExtractor();
        if(Settings.queue.size() > 0) {
            AnimeEvent event = Settings.queue.front();
            if (!event.getPath().isEmpty()){
                anime = event.getPath().toString();
                ExtractData x = extractor.extract(event);
                System.out.println(x.getName());
            }
        }
        statusLabel.setText(anime);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        AnimeEventHandler eventHandler = new AnimeEventHandler(currentAnimeLabel, progressBar);
        service = new ScheduledService<Void>() {
            @Override
            protected Task<Void> createTask() {
                return new Task<Void> () {
                    @Override
                    protected Void call() {
                        eventHandler.handle();
                        return null;
                    }
                };
            }
        };

        service.setPeriod(Duration.seconds(1));
        service.start();
    }
}