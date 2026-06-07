package org.animetracker.model;

public class ExtractData {
    private String name;
    private int episode;
    private int season;

    public ExtractData(String name, int episode, int season) {
        this.episode = episode;
        this.name = name;
        this.season = season;
    }

    public String getName() {
        return name;
    }

    public int getEpisode() {
        return episode;
    }

    public int getSeason() {
        return season;
    }
}
