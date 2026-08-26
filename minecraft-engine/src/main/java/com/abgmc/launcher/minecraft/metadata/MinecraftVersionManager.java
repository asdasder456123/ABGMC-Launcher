package com.abgmc.launcher.minecraft.metadata;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class MinecraftVersionManager {

    private final Path versionsDirectory;

    public MinecraftVersionManager(Path versionsDirectory) {
        this.versionsDirectory = Objects.requireNonNull(versionsDirectory)
                .toAbsolutePath()
                .normalize();
    }

    public Path versionDirectory(String version) {
        if (version == null || version.isBlank()) {
            throw new IllegalArgumentException("Minecraft version cannot be empty");
        }

        return versionsDirectory.resolve(version);
    }

    public Path metadataPath(String version) {
        return versionDirectory(version)
                .resolve(version + ".json");
    }

    public Path clientJar(String version) {
        return versionDirectory(version)
                .resolve(version + ".jar");
    }

    public boolean isInstalled(String version) {
        return Files.isRegularFile(metadataPath(version))
                && Files.isRegularFile(clientJar(version));
    }
}
