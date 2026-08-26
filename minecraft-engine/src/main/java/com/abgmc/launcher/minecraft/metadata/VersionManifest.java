package com.abgmc.launcher.minecraft.metadata;

import java.net.URI;
import java.util.List;
import java.util.Objects;

public record VersionManifest(
        Latest latest,
        List<VersionEntry> versions
) {
    public VersionManifest {
        Objects.requireNonNull(latest, "latest");
        versions = List.copyOf(versions == null ? List.of() : versions);
    }

    public record Latest(
            String release,
            String snapshot
    ) {}

    public record VersionEntry(
            String id,
            String type,
            String url
    ) {
        public VersionEntry {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(url, "url");
            URI.create(url);
        }
    }

    public VersionEntry find(String id) {
        return versions.stream()
                .filter(v -> v.id().equals(id))
                .findFirst()
                .orElse(null);
    }
}
