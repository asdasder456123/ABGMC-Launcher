package com.abgmc.launcher.minecraft.metadata;

import java.nio.file.Path;
import java.util.Objects;

public final class VersionPaths {

    private final Path minecraftDirectory;

    public VersionPaths(Path minecraftDirectory) {
        this.minecraftDirectory = Objects.requireNonNull(minecraftDirectory)
                .toAbsolutePath()
                .normalize();
    }

    public Path versions() {
        return minecraftDirectory.resolve("versions");
    }

    public Path version(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Version id cannot be empty");
        }

        return versions().resolve(id);
    }

    public Path metadata(String id) {
        return version(id).resolve(id + ".json");
    }

    public Path clientJar(String id) {
        return version(id).resolve(id + ".jar");
    }

    public Path libraries() {
        return minecraftDirectory.resolve("libraries");
    }

    public Path assets() {
        return minecraftDirectory.resolve("assets");
    }

    public Path assetObjects() {
        return assets().resolve("objects");
    }

    public Path assetIndexes() {
        return assets().resolve("indexes");
    }
}
