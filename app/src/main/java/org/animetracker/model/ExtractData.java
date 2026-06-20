package org.animetracker.model;

public class ExtractData {
    private String name;
    private int episode;
    private int season;
    private String parentPath;

    public ExtractData(String name, int episode, int season, String parentPath) {
        this.episode = episode;
        this.name = name;
        this.season = season;
        this.parentPath = parentPath;
    }

    public String getParentPath() {
        return parentPath;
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
