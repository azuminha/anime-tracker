package org.animetracker.scanner;

import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

class FakeProcessHandle implements ProcessHandle {
    private final long pid;
    private final Info info;

    FakeProcessHandle(long pid, String command, String commandLine) {
        this.pid = pid;
        this.info = new FakeInfo(command, commandLine);
    }

    @Override
    public long pid() {
        return pid;
    }

    @Override
    public Optional<ProcessHandle> parent() {
        return Optional.empty();
    }

    @Override
    public Stream<ProcessHandle> children() {
        return Stream.empty();
    }

    @Override
    public Stream<ProcessHandle> descendants() {
        return Stream.empty();
    }

    @Override
    public Info info() {
        return info;
    }

    @Override
    public CompletableFuture<ProcessHandle> onExit() {
        return CompletableFuture.completedFuture(this);
    }

    @Override
    public boolean supportsNormalTermination() {
        return false;
    }

    @Override
    public boolean destroy() {
        return false;
    }

    @Override
    public boolean destroyForcibly() {
        return false;
    }

    @Override
    public boolean isAlive() {
        return false;
    }

    @Override
    public int compareTo(ProcessHandle other) {
        return Long.compare(pid, other.pid());
    }

    private static class FakeInfo implements ProcessHandle.Info {
        private final String command;
        private final String commandLine;

        FakeInfo(String command, String commandLine) {
            this.command = command;
            this.commandLine = commandLine;
        }

        @Override
        public Optional<String> command() {
            return Optional.ofNullable(command);
        }

        @Override
        public Optional<String> commandLine() {
            return Optional.ofNullable(commandLine);
        }

        @Override
        public Optional<String[]> arguments() {
            return commandLine()
                .map(line -> Arrays.stream(line.split(" "))
                    .filter(argument -> !argument.isBlank())
                    .toArray(String[]::new));
        }

        @Override
        public Optional<Instant> startInstant() {
            return Optional.empty();
        }

        @Override
        public Optional<Duration> totalCpuDuration() {
            return Optional.empty();
        }

        @Override
        public Optional<String> user() {
            return Optional.empty();
        }
    }
}
