package com.abgmc.launcher.minecraft;

import com.abgmc.launcher.core.GameDirectory;
import com.abgmc.launcher.core.MinecraftVersion;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class MinecraftVersionManager {

    private final GameDirectory gameDirectory;

    public MinecraftVersionManager(GameDirectory gameDirectory) {
        this.gameDirectory = Objects.requireNonNull(gameDirectory, "gameDirectory");
    }

    public Path versionDirectory(MinecraftVersion version) {
        Objects.requireNonNull(version, "version");
        return gameDirectory.versions().resolve(version.id());
    }

    public Path versionJson(MinecraftVersion version) {
        return versionDirectory(version).resolve(version.id() + ".json");
    }

    public Path versionJar(MinecraftVersion version) {
        return versionDirectory(version).resolve(version.id() + ".jar");
    }

    public boolean isInstalled(MinecraftVersion version) {
        return Files.isRegularFile(versionJson(version))
                && Files.isRegularFile(versionJar(version));
    }

    public List<MinecraftVersion> installedVersions() {
        List<MinecraftVersion> result = new ArrayList<>();

        if (!Files.isDirectory(gameDirectory.versions())) {
            return List.of();
        }

        try (var stream = Files.list(gameDirectory.versions())) {
            stream.filter(Files::isDirectory)
                    .forEach(path -> {
                        String id = path.getFileName().toString();
                        Path json = path.resolve(id + ".json");

                        if (Files.isRegularFile(json)) {
                            result.add(new MinecraftVersion(id, "unknown"));
                        }
                    });
        } catch (IOException ignored) {
        }

        return List.copyOf(result);
    }
}
