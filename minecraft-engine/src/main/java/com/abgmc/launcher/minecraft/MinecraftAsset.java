package com.abgmc.launcher.minecraft;

import java.util.Objects;

public record MinecraftAsset(
        String id,
        String hash,
        long size
) {
    public MinecraftAsset {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(hash, "hash");

        if (size < 0) {
            throw new IllegalArgumentException("Asset size cannot be negative");
        }
    }

    public String hashPrefix() {
        if (hash.length() < 2) {
            throw new IllegalStateException("Invalid asset hash");
        }

        return hash.substring(0, 2);
    }
}
