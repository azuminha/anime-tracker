package org.animetracker.services;


import org.animetracker.config.Settings;
import org.animetracker.events.AnimeEvent;
import org.animetracker.model.ExtractData;
import org.animetracker.services.extrators.GreedyExtractor;
import org.animetracker.services.extrators.ExtractorInterface;

public class AnimeEventExtractor {
    private ExtractorInterface extractor;

    public AnimeEventExtractor() {
        if (Settings.extractor == 1) {
            this.extractor = new GreedyExtractor();
        }else{
            this.extractor = new GreedyExtractor();
        }
    }

    public ExtractData extract(AnimeEvent event) {
        if (!event.getPath().isPresent())
            throw new AssertionError("Event must have a path");

        String path = event.getPath().get();
        ExtractData data = this.extractor.extract(path);
        return data;
    }

}
