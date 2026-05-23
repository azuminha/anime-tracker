package org.animetracker.events;
import org.animetracker.events.AnimeEvent;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class EventQueue {
    private static BlockingQueue<AnimeEvent> queue = new LinkedBlockingQueue<AnimeEvent>();

    public void insert(AnimeEvent event) {
        for (int i = 0; i < 3; ++i) {
            try {
                queue.put(event);
                return;
            } catch (Exception e) {
                continue;
            }
        }
    }

    public AnimeEvent front() {
        for (int i = 0; i < 3; ++i) {
            try {
                return queue.take();
            } catch (Exception e) {
                continue;
            }
        }
        return null;
    }

    public int size() {
        return queue.size();
    }

    public BlockingQueue<AnimeEvent> getQueue() {
        return this.queue;
    }
}
