package org.animetracker.scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.animetracker.scanner.ProcessModel.MediaPlayer;

class ProcessScannerTest {
    private final ProcessScanner scanner = new ProcessScanner();

    @Test
    void scanReturnsAList() {
        List<ProcessModel> result = scanner.scan();

        assertNotNull(result);
    }

    @Test
    void executableNameReturnsOnlyTheCommandFileName() {
        assertEquals("mpv", scanner.executableName("/usr/bin/mpv"));
        assertEquals("vlc", scanner.executableName("/usr/bin/vlc"));
    }

    @Test
    void executableNameReturnsEmptyWhenCommandIsBlank() {
        assertEquals("", scanner.executableName(null));
        assertEquals("", scanner.executableName(""));
        assertEquals("", scanner.executableName("   "));
    }

    @Test
    void fromProcessReturnsModelWhenProcessCommandIsMediaPlayer() {
        String command = "/usr/bin/mpv";
        String commandLine = "/usr/bin/mpv --player-operation-mode=pseudo-gui -- /home/xyz/Downloads/[TESTE] test - 0X (1080p) [2362E95A].mkv";
        ProcessHandle process = new FakeProcessHandle(12345, command, commandLine);

        Optional<ProcessModel> result = scanner.fromProcess(process);

        assertTrue(result.isPresent());
        ProcessModel model = result.get();
        assertEquals(MediaPlayer.MPV, model.mediaPlayer());
        assertEquals(12345, model.pid());
        assertEquals(command, model.command());
        assertEquals(commandLine, model.commandLine());
        assertEquals("", model.path());
    }

    @Test
    void fromProcessReturnsEmptyWhenProcessCommandIsNotMediaPlayer() {
        ProcessHandle process = new FakeProcessHandle(12345, "/usr/bin/firefox", "/usr/bin/firefox");

        Optional<ProcessModel> result = scanner.fromProcess(process);

        assertTrue(result.isEmpty());
    }

    @Test
    void firstMediaArgumentReturnsPathFromMpvCommandLineArguments() {
        String expectedPath = "/home/xyz/Downloads/[TESTE] test - 0X (1080p) [2362E95A].mkv";
        String[] arguments = {
            "/usr/bin/mpv",
            "--player-operation-mode=pseudo-gui",
            "--",
            expectedPath
        };

        assertEquals(expectedPath, scanner.firstMediaArgument(arguments));
    }

    @Test
    void firstMediaArgumentReturnsEmptyWhenThereIsNoMediaPath() {
        String[] arguments = {
            "/usr/bin/mpv",
            "--player-operation-mode=pseudo-gui",
            "--fullscreen"
        };

        assertEquals("", scanner.firstMediaArgument(arguments));
    }
}
