package com.abgmc.launcher.core;

import java.util.Objects;

public record MinecraftVersion(
        String id,
        String type
) {
    public MinecraftVersion {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(type, "type");

        if (id.isBlank()) {
            throw new IllegalArgumentException("Minecraft version ID cannot be empty");
        }
    }

    public boolean isRelease() {
        return "release".equalsIgnoreCase(type);
    }

    public boolean isSnapshot() {
        return "snapshot".equalsIgnoreCase(type);
    }
}
