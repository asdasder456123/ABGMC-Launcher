package com.abgmc.launcher.minecraft.loader;

import com.abgmc.launcher.minecraft.MinecraftLaunchData;
import com.abgmc.launcher.minecraft.MinecraftLibrary;
import com.abgmc.launcher.minecraft.MinecraftMetadata;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class MinecraftLaunchDataBuilder {

    public MinecraftLaunchData build(
            MinecraftMetadata metadata,
            Path gameDirectory,
            Path librariesDirectory,
            Path assetsDirectory,
            Path versionJar
    ) {
        Objects.requireNonNull(metadata, "metadata");
        Objects.requireNonNull(gameDirectory, "gameDirectory");
        Objects.requireNonNull(librariesDirectory, "librariesDirectory");
        Objects.requireNonNull(assetsDirectory, "assetsDirectory");
        Objects.requireNonNull(versionJar, "versionJar");

        List<Path> classpath = new ArrayList<>();

        if (Files.isRegularFile(versionJar)) {
            classpath.add(versionJar);
        }

        for (MinecraftLibrary library : metadata.libraries()) {
            Path libraryFile = librariesDirectory.resolve(
                    library.artifactPath()
            );

            if (Files.isRegularFile(libraryFile)) {
                classpath.add(libraryFile);
            }
        }

        return new MinecraftLaunchData(
                metadata,
                gameDirectory,
                librariesDirectory,
                assetsDirectory,
                classpath,
                Map.of()
        );
    }
}
