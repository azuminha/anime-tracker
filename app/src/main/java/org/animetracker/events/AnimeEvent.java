package org.animetracker.events;

import java.util.Optional;

public class AnimeEvent {
    public enum Type {
        STARTED,
        STOPPED
    }

    private final Type type;
    private final Long pid;
    private final String path;

    public AnimeEvent(Type type, Long pid, String path) {
        this.type = type;
        this.pid = pid;
        this.path = path;
    }

    public Type getType() {
        return type;
    }

    public Long getPid() {
        return pid;
    }

    public Optional<String> getPath() {
        return Optional.ofNullable(path);
    }
}