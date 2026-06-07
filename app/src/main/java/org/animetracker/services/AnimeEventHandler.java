package org.animetracker.services;

import java.util.Optional;

import org.animetracker.api.Anilist;
import org.animetracker.api.ApiInterface;
import org.animetracker.config.Settings;
import org.animetracker.events.AnimeEvent;
import org.animetracker.model.AnilistData;
import org.animetracker.model.ExtractData;

import javafx.application.Platform;
import javafx.scene.control.Label;

public class AnimeEventHandler {
    int count = 0;
    Label currentAnimeLabel;
    private AnimeEventExtractor eventExtractor;

    public AnimeEventHandler(Label currentAnimeLabel) {
        this.eventExtractor = new AnimeEventExtractor();
        this.currentAnimeLabel = currentAnimeLabel;
    }

    private void handle_event(AnimeEvent animeEvent) {
        ExtractData data = eventExtractor.extract(animeEvent);
        ApiInterface api = new Anilist();
        System.out.println("Searching ...");
        Optional<AnilistData> apiDataOpt = api.search(data.getName());
        if (apiDataOpt.isEmpty()) {
            System.out.printf("FAILED TO RETRIEVE API DATA FOR ANIME: %s\n", data.getName());
            return;
        }

        AnilistData apiData = apiDataOpt.get();
        System.out.println(apiData);

        Platform.runLater(() -> {
            this.currentAnimeLabel.setText(apiData.name);
        });  
    }

    public void handle() {
        while (Settings.queue.size() > 0) {
            AnimeEvent animeEvent = Settings.queue.front();
            this.handle_event(animeEvent);
        }
    }
}
