package com.abgmc.launcher.minecraft;

import com.abgmc.launcher.minecraft.launch.MinecraftLaunchConfiguration;
import com.abgmc.launcher.minecraft.launch.MinecraftLauncher;

import java.nio.file.Path;
import java.util.Objects;

public final class MinecraftEngine {

    private final MinecraftLauncher launcher;

    public MinecraftEngine() {
        this.launcher = new MinecraftLauncher();
    }

    public Process launch(
            Path javaExecutable,
            MinecraftLaunchConfiguration configuration
    ) throws java.io.IOException {

        Objects.requireNonNull(javaExecutable);
        Objects.requireNonNull(configuration);

        return launcher.launch(
                javaExecutable,
                configuration
        );
    }
}
