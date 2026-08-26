package com.abgmc.launcher.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LaunchProfile {

    private final String name;
    private final MinecraftInstance instance;
    private final int memoryMb;
    private final List<String> jvmArguments;
    private final List<String> gameArguments;

    public LaunchProfile(
            String name,
            MinecraftInstance instance,
            int memoryMb,
            List<String> jvmArguments,
            List<String> gameArguments
    ) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Profile name cannot be empty");
        }

        if (memoryMb < 256) {
            throw new IllegalArgumentException("Memory must be at least 256 MB");
        }

        this.name = name;
        this.instance = instance;
        this.memoryMb = memoryMb;
        this.jvmArguments = List.copyOf(
                jvmArguments == null ? List.of() : jvmArguments
        );
        this.gameArguments = List.copyOf(
                gameArguments == null ? List.of() : gameArguments
        );
    }

    public String getName() {
        return name;
    }

    public MinecraftInstance getInstance() {
        return instance;
    }

    public int getMemoryMb() {
        return memoryMb;
    }

    public List<String> getJvmArguments() {
        return Collections.unmodifiableList(new ArrayList<>(jvmArguments));
    }

    public List<String> getGameArguments() {
        return Collections.unmodifiableList(new ArrayList<>(gameArguments));
    }
}
