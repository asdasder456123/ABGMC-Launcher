package com.abgmc.launcher.minecraft;

import java.util.List;
import java.util.Objects;

public record MinecraftLibrary(
        String name,
        String artifactPath,
        String url,
        String sha1,
        long size,
        List<String> allowedOs
) {
    public MinecraftLibrary {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(artifactPath, "artifactPath");
        Objects.requireNonNull(url, "url");

        allowedOs = List.copyOf(
                allowedOs == null ? List.of() : allowedOs
        );
    }

    public boolean isAllowedOn(String operatingSystem) {
        if (allowedOs.isEmpty()) {
            return true;
        }

        return allowedOs.stream()
                .anyMatch(os -> os.equalsIgnoreCase(operatingSystem));
    }
}
