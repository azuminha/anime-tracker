package org.animetracker.config;

import org.animetracker.events.EventQueue;

public class Settings {
    public EventQueue queue;
    
    public Settings() {
        this.queue = new EventQueue();
    }
}
