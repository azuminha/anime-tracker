package org.animetracker.ui;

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

    @FXML
    private void onScanClicked() {
        statusLabel.setText("Escaneando...");
    }
}