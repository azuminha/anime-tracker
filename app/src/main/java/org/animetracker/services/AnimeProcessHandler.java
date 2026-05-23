package org.animetracker.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.animetracker.events.AnimeEvent;
import org.animetracker.events.EventQueue;
import org.animetracker.scanner.ProcessModel;
import org.animetracker.scanner.ProcessScanner;

public class AnimeProcessHandler {
    private static AnimeProcessHandler instance;
    ProcessScanner scanner;
    EventQueue queue;
    Set<Long> existingPids;

    private AnimeProcessHandler() {
        this.scanner = new ProcessScanner();//mudar scanner
        this.queue = new EventQueue(); //mudar queue
        this.existingPids = new TreeSet<>();
    }

    AnimeProcessHandler(ProcessScanner scanner, EventQueue queue) {
        this.scanner = scanner;
        this.queue = queue;
        this.existingPids = new TreeSet<>();
    }

    public static AnimeProcessHandler getInstance() {
        AnimeProcessHandler result = instance;
        if (result != null)
            return result;

        synchronized(AnimeProcessHandler.class) {
            if (instance == null)
                instance = new AnimeProcessHandler();
            return instance;
        }
    }

    public void handle() {
        try {
            
            System.out.println("Handling ..." + this.queue.getQueue());
            List<ProcessModel> processes = this.scanner.scan();

            List<AnimeEvent> startEvents = this.getAddEvents(processes);
            List<AnimeEvent> endEvents = this.getRemoveEvents(processes);
            List<AnimeEvent> allEvents = new ArrayList<>(startEvents);
            allEvents.addAll(endEvents);
            this.addEventsToQueue(allEvents);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private List<AnimeEvent> getAddEvents(List<ProcessModel> processes) {
        List<AnimeEvent> ret = new ArrayList<AnimeEvent>();
        for(ProcessModel p: processes) {
            Long pid = p.pid();
            if (!this.existingPids.contains(pid)) {
                this.existingPids.add(pid);
                ret.add(new AnimeEvent(
                    AnimeEvent.Type.STARTED,
                    p.pid(),
                    p.path()
                ));
            }
        }
        return ret;
    }

    private List<AnimeEvent> getRemoveEvents(List<ProcessModel> processes) {
        List<AnimeEvent> ret = new ArrayList<AnimeEvent>();
        if (this.existingPids.size() == 0)
            return ret;

        for(Long pid: this.existingPids) {
            boolean ok = false;
            for (ProcessModel p: processes) {
                ok |= p.pid() == pid;
            }
            if (!ok) {
                ret.add(new AnimeEvent(
                    AnimeEvent.Type.STOPPED,
                    pid,
                    null
                ));
            }
        }

        // remove pids
        for(AnimeEvent e: ret)
            this.existingPids.remove(e.getPid());
        
        return ret;
    }

    private void addEventsToQueue(List<AnimeEvent> events) {
        for(AnimeEvent e: events) {
            System.out.println(e.getPath());
            queue.insert(e);
        }
    }
}
