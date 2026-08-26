package com.abgmc.launcher.minecraft;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public record MinecraftLaunchData(
        MinecraftMetadata metadata,
        Path gameDirectory,
        Path librariesDirectory,
        Path assetsDirectory,
        List<Path> classpath,
        Map<String, String> arguments
) {
    public MinecraftLaunchData {
        classpath = List.copyOf(classpath == null ? List.of() : classpath);
        arguments = Map.copyOf(arguments == null ? Map.of() : arguments);
    }
}
