package com.abgmc.launcher.minecraft.metadata;

import java.nio.file.Path;
import java.util.List;

public record MinecraftLaunchData(
        String version,
        Path clientJar,
        List<Path> libraries,
        List<String> classpath
) {
    public MinecraftLaunchData {
        libraries = List.copyOf(
                libraries == null ? List.of() : libraries
        );

        classpath = List.copyOf(
                classpath == null ? List.of() : classpath
        );
    }
}
