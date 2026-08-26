package com.abgmc.launcher.minecraft.metadata;

import java.nio.file.Path;
import java.util.List;

public record MinecraftInstallation(
        String version,
        Path versionDirectory,
        Path metadata,
        Path clientJar,
        List<Path> libraries
) {
    public MinecraftInstallation {
        libraries = List.copyOf(
                libraries == null ? List.of() : libraries
        );
    }
}
