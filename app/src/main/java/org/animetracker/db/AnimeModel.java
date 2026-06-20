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
    private String status;
    private String season;
    private Integer duration;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSeason() {
        return season;
    }

    public void setSeason(String season) {
        this.season = season;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public AnimeModel() {
    }

    public AnimeModel(String name, int episodes, int currentEpisode, int anilistId, String path, String status,
            String season, Integer duration) {
        this.name = name;
        this.episodes = episodes;
        this.anilistId = anilistId;
        this.path = path;
        this.currentEpisode = currentEpisode;
        this.status = status;
        this.season = season;
        this.duration = duration;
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
