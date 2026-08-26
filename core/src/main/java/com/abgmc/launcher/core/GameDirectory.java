package com.abgmc.launcher.core;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public final class GameDirectory {

    private final Path root;

    public GameDirectory(Path root) {
        this.root = root.toAbsolutePath().normalize();
    }

    public Path root() {
        return root;
    }

    public Path versions() {
        return root.resolve("versions");
    }

    public Path libraries() {
        return root.resolve("libraries");
    }

    public Path assets() {
        return root.resolve("assets");
    }

    public Path instances() {
        return root.resolve("instances");
    }

    public Path logs() {
        return root.resolve("logs");
    }

    public Path natives() {
        return root.resolve("natives");
    }

    public void createStructure() throws IOException {
        Files.createDirectories(versions());
        Files.createDirectories(libraries());
        Files.createDirectories(assets());
        Files.createDirectories(instances());
        Files.createDirectories(logs());
        Files.createDirectories(natives());
    }
}
