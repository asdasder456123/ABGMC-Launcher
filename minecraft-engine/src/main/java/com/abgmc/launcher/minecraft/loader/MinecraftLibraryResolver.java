package com.abgmc.launcher.minecraft.loader;

import com.abgmc.launcher.minecraft.MinecraftLibrary;
import com.abgmc.launcher.minecraft.MinecraftMetadata;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public final class MinecraftLibraryResolver {

    public List<Path> resolveClasspath(
            MinecraftMetadata metadata,
            Path librariesDirectory,
            Path versionJar
    ) {
        Objects.requireNonNull(metadata, "metadata");
        Objects.requireNonNull(librariesDirectory, "librariesDirectory");
        Objects.requireNonNull(versionJar, "versionJar");

        List<Path> result = new ArrayList<>();

        if (Files.isRegularFile(versionJar)) {
            result.add(versionJar);
        }

        String os = currentMinecraftOs();

        for (MinecraftLibrary library : metadata.libraries()) {
            if (!library.isAllowedOn(os)) {
                continue;
            }

            Path file = librariesDirectory.resolve(library.artifactPath());

            if (Files.isRegularFile(file)) {
                result.add(file);
            }
        }

        return List.copyOf(result);
    }

    private String currentMinecraftOs() {
        String name = System.getProperty("os.name", "")
                .toLowerCase(Locale.ROOT);

        if (name.contains("win")) {
            return "windows";
        }

        if (name.contains("mac")) {
            return "osx";
        }

        return "linux";
    }
}
