package org.animetracker.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.animetracker.config.Settings;
import org.animetracker.events.AnimeEvent;
import org.animetracker.events.AnimeEvent.Type;
import org.animetracker.model.ExtractData;
import org.junit.jupiter.api.Test;

public class AnimeEventExtractorTest {
    private AnimeEvent createEventTest(String path) {
        return new AnimeEvent(Type.STARTED, 123456L, path);
    }

    @Test
    void greedyName1() {
        AnimeEvent event = this.createEventTest("/home/leo/Downloads/[Trix] Tensei Shitara Slime Datta Ken S01+02+OADs+Tensura Nikki - AV1/02 - OADs/[Trix] Tensei Shitara Slime Datta Ken - S01OAD01 (BD 1080p AV1).mkv");
        Settings.extractor = 1;
        AnimeEventExtractor extractor = new AnimeEventExtractor();
        ExtractData data = extractor.extract(event);
        assertEquals(data.getName(), "Tensei Shitara Slime Datta Ken");
        assertEquals(data.getEpisode(), 1);
        assertEquals(data.getSeason(), 1);
    }

    @Test
    void greedyName2() {
         AnimeEvent event = this.createEventTest("/home/leo/Downloads/[Erai-raws] Liar Game - 04 [1080p CR WEBRip HEVC AAC][MultiSub][73D39D91].mkv");
        Settings.extractor = 1;
        AnimeEventExtractor extractor = new AnimeEventExtractor();
        ExtractData data = extractor.extract(event);
        assertEquals(data.getName(), "Liar Game");
        assertEquals(data.getEpisode(), 4);
        assertEquals(data.getSeason(), 1);
    }
    
    @Test
    void greedyName3() {
         AnimeEvent event = this.createEventTest("./[Erai-raws] Sousou no Frieren 2nd Season - 03 [1080p CR WEBRip HEVC AAC][MultiSub][4CBD8375].mkv");
        Settings.extractor = 1;
        AnimeEventExtractor extractor = new AnimeEventExtractor();
        ExtractData data = extractor.extract(event);
        assertEquals(data.getName(), "Sousou no Frieren 2nd Season");
        assertEquals(data.getEpisode(), 3);
        assertEquals(data.getSeason(), 2);
    }
}
