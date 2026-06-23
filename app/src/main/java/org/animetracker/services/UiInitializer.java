package org.animetracker.services;

import java.util.List;

import org.animetracker.db.AnimeRepository;
import org.animetracker.model.Anime;
import org.animetracker.model.AnimeEntry;

import javafx.application.Platform;
import javafx.collections.ObservableList;

/**
 * UiInitializer
 */
public class UiInitializer {
    public UiInitializer() {
    }

    public void init(ObservableList<AnimeEntry> data) {
        AnimeRepository repository = new AnimeRepository();

        List<Anime> animes = repository.getAll();
        for (Anime anime : animes) {
            String progress = anime.currentEpisode() + "/" + anime.totalEpisodes();
            // TODO: pegar as infos corretas
            Platform.runLater(() -> {
                data.add(new AnimeEntry(anime.anilistID(), anime.animeName(), progress, 0, "nada", anime.season(),
                        "last watched"));
            });
        }
    }
}
