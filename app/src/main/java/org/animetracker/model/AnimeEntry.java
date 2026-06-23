package org.animetracker.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * AnimeEntry
 */
public class AnimeEntry {
    private final int anilistId;
    private final StringProperty anime = new SimpleStringProperty();
    private final StringProperty progress = new SimpleStringProperty();
    private final IntegerProperty score = new SimpleIntegerProperty();
    private final StringProperty type = new SimpleStringProperty();
    private final StringProperty season = new SimpleStringProperty();
    private final StringProperty lastWatched = new SimpleStringProperty();

    public AnimeEntry(int anilistId, String anime, String progress, int score,
            String type, String season, String lastWatched) {
        this.anilistId = anilistId;
        this.anime.set(anime);
        this.progress.set(progress);
        this.score.set(score);
        this.type.set(type);
        this.season.set(season);
        this.lastWatched.set(lastWatched);
    }

    public int getAnilistId() {
        return anilistId;
    }

    public void setAnime(String value) {
        anime.set(value);
    }

    public void setProgress(String value) {
        progress.set(value);
    }

    public void setScore(int value) {
        score.set(value);
    }

    public void setType(String value) {
        type.set(value);
    }

    public void setSeason(String value) {
        season.set(value);
    }

    public void setLastWatched(String value) {
        lastWatched.set(value);
    }

    public String getAnime() {
        return anime.get();
    }

    public String getProgress() {
        return progress.get();
    }

    public Integer getScore() {
        return score.get();
    }

    public String getType() {
        return type.get();
    }

    public String getSeason() {
        return season.get();
    }

    public String getLastWatched() {
        return lastWatched.get();
    }

    public StringProperty animeProperty() {
        return anime;
    }

    public StringProperty progressProperty() {
        return progress;
    }

    public IntegerProperty scoreProperty() {
        return score;
    }

    public StringProperty typeProperty() {
        return type;
    }

    public StringProperty seasonProperty() {
        return season;
    }

    public StringProperty lastWatchedProperty() {
        return lastWatched;
    }
}
