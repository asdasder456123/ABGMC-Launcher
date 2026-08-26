package com.abgmc.launcher.minecraft.launch;

import java.io.IOException;
import java.nio.file.Files;
import java.util.Objects;

public final class MinecraftLauncher {

    private final MinecraftCommandBuilder commandBuilder;

    public MinecraftLauncher() {
        this.commandBuilder = new MinecraftCommandBuilder();
    }

    public Process launch(
            java.nio.file.Path javaExecutable,
            MinecraftLaunchConfiguration configuration
    ) throws IOException {

        Objects.requireNonNull(javaExecutable);
        Objects.requireNonNull(configuration);

        Files.createDirectories(
                configuration.gameDirectory()
        );

        ProcessBuilder builder = new ProcessBuilder(
                commandBuilder.build(
                        javaExecutable,
                        configuration
                )
        );

        builder.directory(
                configuration.gameDirectory()
                        .toFile()
        );

        builder.redirectErrorStream(true);

        return builder.start();
    }
}
