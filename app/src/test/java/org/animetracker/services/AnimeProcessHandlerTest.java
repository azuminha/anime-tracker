package org.animetracker.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;
import java.util.Optional;

import org.animetracker.events.AnimeEvent;
import org.animetracker.events.EventQueue;
import org.animetracker.scanner.ProcessModel;
import org.animetracker.scanner.ProcessModel.MediaPlayer;
import org.animetracker.scanner.ProcessScanner;
import org.junit.jupiter.api.Test;

public class AnimeProcessHandlerTest {
    private final EventQueue queue = new EventQueue();

    @Test
    void handlePublishesStartedEventForNewProcess() {
        FakeProcessScanner scanner = new FakeProcessScanner();
        AnimeProcessHandler handler = new AnimeProcessHandler(scanner, queue);
        scanner.setProcesses(List.of(process(123, "/anime/episode-01.mkv")));

        handler.handle();

        AnimeEvent event = queue.front();
        assertEquals(AnimeEvent.Type.STARTED, event.getType());
        assertEquals(123, event.getPid());
        assertEquals(Optional.of("/anime/episode-01.mkv"), event.getPath());
    }

    @Test
    void handlePublishesStoppedEventWhenProcessDisappears() {
        FakeProcessScanner scanner = new FakeProcessScanner();
        AnimeProcessHandler handler = new AnimeProcessHandler(scanner, queue);
        scanner.setProcesses(List.of(process(123, "/anime/episode-01.mkv")));
        handler.handle();
        queue.front();

        scanner.setProcesses(List.of());
        handler.handle();

        AnimeEvent event = queue.front();
        assertEquals(AnimeEvent.Type.STOPPED, event.getType());
        assertEquals(123, event.getPid());
        assertEquals(Optional.empty(), event.getPath());
    }

    // TODO: adicionar um teste que adiciona1 adiciona2, deleta1 e deleta2

    private ProcessModel process(long pid, String path) {
        return new ProcessModel(
            MediaPlayer.MPV,
            pid,
            "/usr/bin/mpv",
            "/usr/bin/mpv " + path,
            path
        );
    }

    private static class FakeProcessScanner extends ProcessScanner {
        private List<ProcessModel> processes = List.of();

        void setProcesses(List<ProcessModel> processes) {
            this.processes = processes;
        }

        @Override
        public List<ProcessModel> scan() {
            return processes;
        }
    }
}
