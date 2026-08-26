package com.abgmc.launcher.minecraft.metadata;

import java.util.Objects;

public final class MinecraftVersionResolver {

    public String resolveRelease(VersionManifest manifest) {
        Objects.requireNonNull(manifest, "manifest");

        if (manifest.latest().release() == null ||
                manifest.latest().release().isBlank()) {
            throw new IllegalStateException(
                    "Latest Minecraft release is unavailable"
            );
        }

        return manifest.latest().release();
    }

    public VersionManifest.VersionEntry resolve(
            VersionManifest manifest,
            String version
    ) {
        Objects.requireNonNull(manifest, "manifest");

        if (version == null || version.isBlank()) {
            version = resolveRelease(manifest);
        }

        VersionManifest.VersionEntry entry = manifest.find(version);

        if (entry == null) {
            throw new IllegalArgumentException(
                    "Minecraft version not found: " + version
            );
        }

        return entry;
    }
}
