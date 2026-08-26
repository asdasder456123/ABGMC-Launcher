package com.abgmc.launcher.core;

import java.nio.file.Path;
import java.util.Objects;

public final class LauncherConfig {

    private final Path gameDirectory;
    private final Path runtimeDirectory;
    private final int minimumMemoryMb;
    private final int maximumMemoryMb;

    public LauncherConfig(
            Path gameDirectory,
            Path runtimeDirectory,
            int minimumMemoryMb,
            int maximumMemoryMb
    ) {
        if (minimumMemoryMb < 256) {
            throw new IllegalArgumentException("Minimum memory must be at least 256 MB");
        }

        if (maximumMemoryMb < minimumMemoryMb) {
            throw new IllegalArgumentException(
                    "Maximum memory cannot be smaller than minimum memory"
            );
        }

        this.gameDirectory = Objects.requireNonNull(gameDirectory);
        this.runtimeDirectory = Objects.requireNonNull(runtimeDirectory);
        this.minimumMemoryMb = minimumMemoryMb;
        this.maximumMemoryMb = maximumMemoryMb;
    }

    public Path getGameDirectory() {
        return gameDirectory;
    }

    public Path getRuntimeDirectory() {
        return runtimeDirectory;
    }

    public int getMinimumMemoryMb() {
        return minimumMemoryMb;
    }

    public int getMaximumMemoryMb() {
        return maximumMemoryMb;
    }
}
