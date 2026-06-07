package org.animetracker;

import org.animetracker.api.Anilist;
import org.animetracker.api.ApiInterface;
import org.animetracker.services.AnimeProcessHandler;
import org.animetracker.ui.MainWindow;
import javafx.application.Application;
import javafx.stage.Stage;

import javafx.concurrent.Task;

public class App extends Application {
    // Talvez mudar para
    @Override
    public void start(Stage stage) {
        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                AnimeProcessHandler handler = AnimeProcessHandler.getInstance();
                while(true) {
                    handler.handle();
                    Thread.sleep(2000);
                }
            }
        };
        Thread backgroundThread = new Thread(task);
        backgroundThread.setDaemon(true);
        backgroundThread.start();
        
        new MainWindow().show(stage);
    }

    public static void main(String[] args) {
        ApiInterface api = new Anilist();
        api.search("Re.zero");
        launch(args);
    }
}