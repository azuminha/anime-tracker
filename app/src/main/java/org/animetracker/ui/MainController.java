package org.animetracker.ui;

import java.net.URL;
import java.util.ResourceBundle;

import org.animetracker.config.Settings;
import org.animetracker.events.AnimeEvent;
import org.animetracker.model.AnimeEntry;
import org.animetracker.model.ExtractData;
import org.animetracker.services.AnimeEventExtractor;
import org.animetracker.services.AnimeEventHandler;
import org.animetracker.services.UiInitializer;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.ScheduledService;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.Duration;

public class MainController implements Initializable {
    // table
    @FXML
    private TableView<AnimeEntry> historyTable;
    @FXML
    private TableColumn<AnimeEntry, String> animeCol;
    @FXML
    private TableColumn<AnimeEntry, String> progressCol;
    @FXML
    private TableColumn<AnimeEntry, Integer> scoreCol;
    @FXML
    private TableColumn<AnimeEntry, String> typeCol;
    @FXML
    private TableColumn<AnimeEntry, String> seasonCol;
    @FXML
    private TableColumn<AnimeEntry, String> lastWatchedCol;

    private final ObservableList<AnimeEntry> data = FXCollections.observableArrayList();
    // -----------------------------------------------------------------------

    @FXML
    private Label currentAnimeLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private ProgressBar progressBar;

    String anime = "Escaneando ...";
    private ScheduledService<Void> service;

    @FXML
    private void onScanClicked() {
        // TODO: Deletar
        AnimeEventExtractor extractor = new AnimeEventExtractor();
        if (Settings.queue.size() > 0) {
            AnimeEvent event = Settings.queue.front();
            if (!event.getPath().isEmpty()) {
                anime = event.getPath().toString();
                ExtractData x = extractor.extract(event);
                System.out.println(x.getName());
            }
        }
        statusLabel.setText(anime);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        this.initHistoryTable();

        AnimeEventHandler eventHandler = new AnimeEventHandler(currentAnimeLabel, progressBar);
        service = new ScheduledService<Void>() {
            @Override
            protected Task<Void> createTask() {
                return new Task<Void>() {
                    @Override
                    protected Void call() {
                        eventHandler.handle(data);
                        return null;
                    }
                };
            }
        };

        service.setPeriod(Duration.seconds(1));
        service.start();
    }

    private void initHistoryTable() {
        animeCol.setCellValueFactory(new PropertyValueFactory<>("anime"));
        progressCol.setCellValueFactory(new PropertyValueFactory<>("progress"));
        scoreCol.setCellValueFactory(new PropertyValueFactory<>("score"));
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        seasonCol.setCellValueFactory(new PropertyValueFactory<>("season"));
        lastWatchedCol.setCellValueFactory(new PropertyValueFactory<>("lastWatched"));
        historyTable.setItems(data);
        UiInitializer uiService = new UiInitializer();
        uiService.init(data);
        // data.add(new AnimeEntry("Frieren", "12/28", 9, "TV", "Fall 2023",
        // "2025-06-20"));
        // AnimeEntry e = data.get(0);
        // e.setProgress("13/28");
    }
}
