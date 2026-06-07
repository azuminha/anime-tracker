package org.animetracker.api;

import java.util.Optional;

import org.animetracker.model.AnilistData;

public interface ApiInterface {
    public Optional<AnilistData> search(String animeName);
}
