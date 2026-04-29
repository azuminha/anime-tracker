package org.animetracker.scanner;

import org.animetracker.scanner.ProcessModel.MediaPlayer;

public class ProcessModel {
    public enum MediaPlayer {
        MPV("mpv"),
        VLC("vlc");
        
        private final String value;

        MediaPlayer(String value) {
            this.value = value;
        }

        public String value() {
            return this.value;
        }
    }

    private final MediaPlayer mediaPlayer;
    private final long pid;
    private final String command;
    private final String commandLine;
    private final String path;

    public ProcessModel(MediaPlayer mediaPlayer, long pid, String command, String commandLine, String path) {
        this.mediaPlayer = mediaPlayer;
        this.pid = pid;
        this.command = command;
        this.commandLine = commandLine;
        this.path = path;
    }


    public MediaPlayer mediaPlayer() {
        return this.mediaPlayer;
    }

    public long pid() {
        return this.pid;
    }

    public String command() {
        return command;
    }

    public String commandLine() {
        return commandLine;
    }

    public String path() {
        return path;
    }

}
