package org.animetracker.model;
// TODO: TROCAR OS MODELS POR RECORDS
public class AnilistData {
    public String name;
    public Integer id;
    public Integer episodes;
    public String status; //maybe changet his
    public String season; // TODO: change this to enum
    public Integer duration; // minutes

    public AnilistData(String name, Integer id, Integer episodes, String status, String season, Integer duration) {
        this.name = name;
        this.id = id;
        this.episodes = episodes;
        this.status = status;
        this.season = season;
        this.duration = duration;
    }
}
