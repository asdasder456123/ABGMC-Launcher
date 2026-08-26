package com.abgmc.launcher.minecraft.metadata;

import java.nio.file.Path;
import java.util.Objects;

public final class AssetResolver {

    private final VersionPaths paths;

    public AssetResolver(VersionPaths paths) {
        this.paths = Objects.requireNonNull(paths);
    }

    public Path index(String assetIndexId) {
        if (assetIndexId == null || assetIndexId.isBlank()) {
            throw new IllegalArgumentException(
                    "Asset index id cannot be empty"
            );
        }

        return paths.assetIndexes()
                .resolve(assetIndexId + ".json");
    }

    public Path object(String hash) {
        if (hash == null || hash.length() < 2) {
            throw new IllegalArgumentException(
                    "Invalid asset hash"
            );
        }

        return paths.assetObjects()
                .resolve(hash.substring(0, 2))
                .resolve(hash);
    }
}
