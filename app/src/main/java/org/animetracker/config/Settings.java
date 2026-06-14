package org.animetracker.config;

import org.animetracker.events.EventQueue;
import org.hibernate.SessionFactory;

public class Settings {
    public static EventQueue queue = new EventQueue();
    public static int extractor = 1;
    public static SessionFactory factory;
    
    public Settings() {
    }

}
