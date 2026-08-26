package com.abgmc.launcher.nativeengine;

import java.nio.file.Files;
import java.nio.file.Path;

public final class NativeLibrary {

    private final String name;
    private final Path path;

    private boolean loaded;

    public NativeLibrary(String name, Path path) {
        this.name = name;
        this.path = path;
    }

    public String name() {
        return name;
    }

    public Path path() {
        return path;
    }

    public boolean exists() {
        return path != null && Files.isRegularFile(path);
    }

    public synchronized void load() {

        if (loaded) {
            return;
        }

        if (!exists()) {
            throw new IllegalStateException(
                    "Native library not found: " + path
            );
        }

        System.load(path.toAbsolutePath().toString());
        loaded = true;
    }

    public boolean isLoaded() {
        return loaded;
    }
}
