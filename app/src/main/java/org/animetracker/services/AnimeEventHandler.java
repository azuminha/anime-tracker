package org.animetracker.services;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.animetracker.api.Anilist;
import org.animetracker.api.ApiInterface;
import org.animetracker.config.Settings;
import org.animetracker.db.AnimeRepository;
import org.animetracker.events.AnimeEvent;
import org.animetracker.events.AnimeEvent.Type;
import org.animetracker.model.AnilistData;
import org.animetracker.model.Anime;
import org.animetracker.model.AnimeEntry;
import org.animetracker.model.ExtractData;

import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

public class AnimeEventHandler {
    public class AnimeSync {
        public AnimeEvent event;
        public AnilistData apiData;
        public LocalDateTime timestamp;
        public boolean updated;
        public String parentPath;
        public int currentEpisode;

        public AnimeSync(AnimeEvent event, AnilistData apiData, LocalDateTime timestamp, boolean updated,
                String parentPath, int currentEpisode) {
            this.event = event;
            this.apiData = apiData;
            this.timestamp = timestamp;
            this.updated = updated;
            this.parentPath = parentPath;
            this.currentEpisode = currentEpisode;
        }
    }

    int count = 0;
    private Label currentAnimeLabel;
    private ProgressBar progressBar;
    private AnimeEventExtractor eventExtractor;
    private Map<Long, AnimeSync> state;

    private ObservableList<AnimeEntry> historyTable;

    public AnimeEventHandler(Label currentAnimeLabel, ProgressBar progressBar) {
        this.eventExtractor = new AnimeEventExtractor();
        this.currentAnimeLabel = currentAnimeLabel;
        this.progressBar = progressBar;
        this.state = new ConcurrentHashMap<Long, AnimeSync>();
    }

    private void handleAnimeState(AnimeEvent animeEvent) {
        Long pid = animeEvent.getPid();
        if (animeEvent.getType() == Type.STOPPED) {
            this.state.remove(pid);
            return;
        }
        ExtractData data = eventExtractor.extract(animeEvent);
        ApiInterface api = new Anilist();
        System.out.println("Searching ...");
        Optional<AnilistData> apiDataOpt = api.search(data.getName());

        // TODO: ASK USER FOR ANILSIT ID
        if (apiDataOpt.isEmpty()) {
            System.out.printf("FAILED TO RETRIEVE API DATA FOR ANIME: %s\n", data.getName());
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        AnilistData apiData = apiDataOpt.get();
        if (!this.state.containsKey(pid))
            this.state.put(pid,
                    new AnimeSync(animeEvent, apiData, now, false, data.getParentPath(), data.getEpisode()));

        Platform.runLater(() -> {
            this.currentAnimeLabel.setText(apiData.name);
        });
    }

    private AnimeEntry findEntry(int anilistId) {
        return this.historyTable.stream()
                .filter(e -> e.getAnilistId() == anilistId)
                .findFirst()
                .orElse(null);
    }

    private void updateDB(AnimeSync sync) {
        AnimeRepository repository = new AnimeRepository();
        Anime anime = repository.findByAnilistId(sync.apiData.id);

        if (anime == null) {
            Long uuid = repository.saveAnime(new Anime(
                    sync.apiData.name,
                    sync.apiData.id,
                    sync.apiData.episodes,
                    sync.apiData.status,
                    sync.currentEpisode,
                    sync.parentPath,
                    sync.apiData.status,
                    sync.apiData.season,
                    sync.apiData.duration));
            System.out.println("print saveAnime: " + uuid);
            String progress = sync.currentEpisode + "/" + sync.apiData.episodes;
            Platform.runLater(() -> {
                this.historyTable.add(
                        new AnimeEntry(sync.apiData.id, sync.apiData.name, progress, 0, "type", sync.apiData.season,
                                "Last watched"));
            });
            return;
        }
        if (anime.currentEpisode() < sync.currentEpisode) {
            repository.updateEpisodeByAnilistId(anime.anilistID(), sync.currentEpisode);
            AnimeEntry animeEntry = this.findEntry(sync.apiData.id);
            String progress = sync.currentEpisode + "/" + sync.apiData.episodes;
            Platform.runLater(() -> {
                animeEntry.setProgress(progress);
            });
        }
    }

    private void updateState() {
        LocalDateTime now = LocalDateTime.now();
        float min = 1.0f;

        for (Map.Entry<Long, AnimeSync> entry : this.state.entrySet()) {
            // Long pid = entry.getKey();
            AnimeSync sync = entry.getValue();
            Long seconds = Duration.between(sync.timestamp, now).toSeconds();
            float progress = 1.0f * seconds / (sync.apiData.duration * 60);
            // System.out.printf("id: %d, progress: %.2f\n", pid, progress);
            if (progress >= 0.00 && !sync.updated) {
                sync.updated = true;
                // Update DB
                this.updateDB(sync);
            }

            min = Math.min(min, progress);
        }

        final float minUpdate = min;
        Platform.runLater(() -> {
            this.progressBar.setProgress(minUpdate);
        });
    }

    public void handle(ObservableList<AnimeEntry> ht) {
        this.historyTable = ht;
        while (Settings.queue.size() > 0) {
            AnimeEvent animeEvent = Settings.queue.front();
            this.handleAnimeState(animeEvent);
        }
        this.updateState();
    }
}
