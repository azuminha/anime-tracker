package org.animetracker.services.extrators;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.animetracker.model.ExtractData;

public class GreedyExtractor implements ExtractorInterface {
    private static final Pattern GROUP_PREFIX = Pattern.compile("^\\[[^\\]]*\\]\\s*");

    private static final Pattern WITH_SEASON_MARKER = Pattern.compile(
            "^(.+?\\s+(?:S(\\d+)|(\\d+)(?:st|nd|rd|th)\\s+Season))\\s+-\\s+"
                    + "(?:S\\d+)?(?:OAD|OVA|EP|E)?(\\d+)");

    private static final Pattern WITHOUT_SEASON_MARKER = Pattern.compile(
            "^(.+?)\\s+-\\s+(?:S(\\d+))?(?:OAD|OVA|EP|E)?(\\d+)");

    // TODO: add more regex patterns
    public ExtractData extract(String path) {
        Path filepath = Paths.get(path);
        String parentPath = filepath.getParent().toString();
        String filename = filepath.getFileName().toString();
        String stripped = GROUP_PREFIX.matcher(filename).replaceFirst("");

        Matcher m1 = WITH_SEASON_MARKER.matcher(stripped);
        if (m1.find()) {
            String name = m1.group(1).trim();
            int season = m1.group(2) != null
                    ? Integer.parseInt(m1.group(2))
                    : Integer.parseInt(m1.group(3));
            int episode = Integer.parseInt(m1.group(4));
            return new ExtractData(name, episode, season, parentPath);
        }

        Matcher m2 = WITHOUT_SEASON_MARKER.matcher(stripped);
        if (m2.find()) {
            String name = m2.group(1).trim();
            int season = m2.group(2) != null ? Integer.parseInt(m2.group(2)) : 1;
            int episode = Integer.parseInt(m2.group(3));
            return new ExtractData(name, episode, season, parentPath);
        }

        return new ExtractData(stripped, 0, 0, parentPath);
    }
}
