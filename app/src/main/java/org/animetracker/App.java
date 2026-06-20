package org.animetracker;

import java.io.FileInputStream;
import java.util.Properties;

import org.animetracker.api.Anilist;
import org.animetracker.api.ApiInterface;
import org.animetracker.config.Settings;
import org.animetracker.db.AnimeModel;
import org.animetracker.services.AnimeProcessHandler;
import org.animetracker.ui.MainWindow;
import org.hibernate.cfg.Configuration;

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
                while (true) {
                    handler.handle();
                    Thread.sleep(2000);
                }
            }
        };
        Thread backgroundThread = new Thread(task);
        backgroundThread.setDaemon(true);
        backgroundThread.start();

        //
        try {
            Properties props = new Properties();
            // TODO: mudar forma de dar load no hibernate
            props.load(new FileInputStream("/home/leo/Desktop/dev/anime-tracker/hibernate.properties"));
            Configuration cfg = new Configuration();
            cfg.setProperties(props);
            cfg.addAnnotatedClass(AnimeModel.class);

            Settings.factory = cfg.buildSessionFactory();
        } catch (Exception e) {
            System.err.println("Erro ao iniciar o Hibernate: " + e.getMessage());
            e.printStackTrace();
        }
        //

        new MainWindow().show(stage);
    }

    public static void main(String[] args) {
        ApiInterface api = new Anilist();
        api.search("Re.zero");
        launch(args);
    }
}
