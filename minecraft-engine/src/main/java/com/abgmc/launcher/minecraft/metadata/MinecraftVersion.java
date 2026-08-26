package com.abgmc.launcher.minecraft.metadata;

import java.util.List;
import java.util.Objects;

public record MinecraftVersion(
        String id,
        String mainClass,
        String clientJar,
        List<String> libraries,
        List<String> gameArguments,
        List<String> jvmArguments
) {
    public MinecraftVersion {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(mainClass, "mainClass");
        libraries = List.copyOf(libraries == null ? List.of() : libraries);
        gameArguments = List.copyOf(gameArguments == null ? List.of() : gameArguments);
        jvmArguments = List.copyOf(jvmArguments == null ? List.of() : jvmArguments);
    }
}
