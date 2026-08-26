package com.abgmc.launcher.minecraft.launch;

import java.nio.file.Path;
import java.util.List;

public record MinecraftLaunchConfiguration(
        String version,
        String mainClass,
        Path gameDirectory,
        Path clientJar,
        List<Path> libraries,
        List<String> gameArguments,
        List<String> jvmArguments
) {
    public MinecraftLaunchConfiguration {
        libraries = List.copyOf(
                libraries == null ? List.of() : libraries
        );
        gameArguments = List.copyOf(
                gameArguments == null ? List.of() : gameArguments
        );
        jvmArguments = List.copyOf(
                jvmArguments == null ? List.of() : jvmArguments
        );
    }
}
