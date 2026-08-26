package com.abgmc.launcher.core;

import java.nio.file.Path;
import java.util.Objects;

public final class MinecraftInstance {

    private final String id;
    private final MinecraftVersion version;
    private final Path directory;

    public MinecraftInstance(
            String id,
            MinecraftVersion version,
            Path directory
    ) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Instance ID cannot be empty");
        }

        this.id = id;
        this.version = Objects.requireNonNull(version, "version");
        this.directory = Objects.requireNonNull(directory, "directory");
    }

    public String getId() {
        return id;
    }

    public MinecraftVersion getVersion() {
        return version;
    }

    public Path getDirectory() {
        return directory;
    }

    @Override
    public String toString() {
        return "MinecraftInstance{" +
                "id='" + id + '\'' +
                ", version=" + version.id() +
                ", directory=" + directory +
                '}';
    }
}
