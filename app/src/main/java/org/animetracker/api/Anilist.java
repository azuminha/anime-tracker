package org.animetracker.api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Optional;

import org.animetracker.model.AnilistData;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Anilist implements ApiInterface {
    private String url = "https://graphql.anilist.co";
    private HttpClient client = HttpClient.newHttpClient();

    public Optional<AnilistData> search(String animeName) {
        String query = """
                query ($search: String) {
                  Media(search: $search, type: ANIME) {
                    id
                    title {
                      romaji
                    }
                    episodes
                    status
                    season
                    duration
                  }
                }
                """;

        String variables = """
                {
                  "search": "%s"
                }
                """.formatted(animeName);

        String body = """
                {
                    "query": %s,
                    "variables": %s
                }
                """.formatted(this.escapeJson(query), variables);

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(body))
            .build();

        try {
            HttpResponse<String> response = this.client.send(request, HttpResponse.BodyHandlers.ofString());
            JsonObject media = JsonParser.parseString(response.body())
                .getAsJsonObject()
                .getAsJsonObject("data")
                .getAsJsonObject("Media");

            int id = media.get("id").getAsInt();
            String name = media.getAsJsonObject("title").get("romaji").getAsString();
            Integer episodes = media.get("episodes").isJsonNull() ? null : media.get("episodes").getAsInt();
            String status = media.get("status").getAsString();
            String season = media.get("season").getAsString();
            int duration = media.get("duration").getAsInt();

            return Optional.of(new AnilistData(name, id, episodes, status, season, duration));
        } catch (Exception e) {
            System.out.printf("Error: %s\n", e.getStackTrace().toString());
            return Optional.empty();
        }
    }

    private String escapeJson(String s) {
        return "\"" + s
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                + "\"";
    }
}
