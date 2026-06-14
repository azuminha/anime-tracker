package org.animetracker.db;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Animes")
public class AnimeModel {
    @Id
    @GeneratedValue
    private Long uuid;

    private String name;
    private int currentEpisode;
    private int episodes;
    private int anilistId;
    private String path;

    public AnimeModel() {}

    public AnimeModel(String name, int episodes, int currentEpisode, int anilistId, String path) {
        this.name = name;
        this.episodes = episodes;
        this.anilistId = anilistId;
        this.path = path;
        this.currentEpisode = currentEpisode;
    }

    public Long getUuid() {
        return uuid;
    }

    public String getName() {
        return name;
    }

    public int getCurrentEpisode() {
        return currentEpisode;
    }

    public int getEpisodes() {
        return episodes;
    }

    public int getAnilistId() {
        return anilistId;
    }

    public String getPath() {
        return path;
    }

    public void setUuid(Long uuid) {
        this.uuid = uuid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCurrentEpisode(int currentEpisode) {
        this.currentEpisode = currentEpisode;
    }

    public void setEpisodes(int episodes) {
        this.episodes = episodes;
    }

    public void setAnilistId(int anilistId) {
        this.anilistId = anilistId;
    }

    public void setPath(String path) {
        this.path = path;
    }

    
}
