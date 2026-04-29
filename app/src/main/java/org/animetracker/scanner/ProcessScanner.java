package org.animetracker.scanner;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.animetracker.scanner.ProcessModel.MediaPlayer;

public class ProcessScanner {
    public List<ProcessModel> scan() {
        List<ProcessModel> mediaProcesses = new ArrayList<>();
        List<ProcessHandle> allProcesses = ProcessHandle.allProcesses().toList();

        for (ProcessHandle process : allProcesses) {
            Optional<ProcessModel> model = fromProcess(process);

            if (!model.isEmpty()) {
                mediaProcesses.add(model.get());
            }
        }

        return mediaProcesses;
    }

    Optional<ProcessModel> fromProcess(ProcessHandle process) {
        ProcessHandle.Info info = process.info();
        String command = info.command().orElse("");
        String commandLine = info.commandLine().orElse(command);
        String executable = executableName(command);

        for (MediaPlayer player: MediaPlayer.values()) {
            if (player.value().equals(executable)) {
                String path = getPathString(process);
                return Optional.of(new ProcessModel(player, process.pid(), command, commandLine, path));
            }
        }

        return Optional.empty();
    }

    String executableName(String command) {
        if (command == null || command.isBlank()) {
            return "";
        }
        
        return Path.of(command).getFileName().toString();
    }


    String getPathString(ProcessHandle process) {
        try {
            Path cmdlinePath = Path.of("/proc", Long.toString(process.pid()), "cmdline");
            String[] arguments = new String(Files.readAllBytes(cmdlinePath), StandardCharsets.UTF_8).split("\u0000");

            if (arguments.length < 2) {
                return "";
            }

            return firstMediaArgument(arguments);
        } catch (IOException e) {
            return "";
        }
    }

    String firstMediaArgument(String[] arguments) {
        for (int i = 1; i < arguments.length; i++) {
            if (!arguments[i].isBlank() && !arguments[i].startsWith("-")) {
                return arguments[i];
            }
        }

        return "";
    }

}
