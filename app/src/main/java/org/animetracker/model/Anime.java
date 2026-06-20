package org.animetracker.model;

public record Anime(
        String animeName,
        int anilistID,
        int totalEpisodes,
        String MediaStatus,
        int currentEpisode,
        String path,
        String status,
        String season,
        Integer duration) {
}
