package com.abgmc.launcher.minecraft;

import java.util.List;
import java.util.Objects;

public final class MinecraftMetadata {

    private final String id;
    private final String type;
    private final String mainClass;
    private final String assetIndex;
    private final List<MinecraftLibrary> libraries;

    public MinecraftMetadata(
            String id,
            String type,
            String mainClass,
            String assetIndex,
            List<MinecraftLibrary> libraries
    ) {
        this.id = Objects.requireNonNull(id);
        this.type = Objects.requireNonNull(type);
        this.mainClass = Objects.requireNonNull(mainClass);
        this.assetIndex = assetIndex;

        this.libraries = List.copyOf(
                libraries == null ? List.of() : libraries
        );
    }

    public String id() {
        return id;
    }

    public String type() {
        return type;
    }

    public String mainClass() {
        return mainClass;
    }

    public String assetIndex() {
        return assetIndex;
    }

    public List<MinecraftLibrary> libraries() {
        return libraries;
    }
}
