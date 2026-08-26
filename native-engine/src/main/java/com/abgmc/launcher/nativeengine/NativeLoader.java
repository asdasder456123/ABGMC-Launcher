package com.abgmc.launcher.nativeengine;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class NativeLoader {

    private final List<NativeLibrary> libraries = new ArrayList<>();

    public NativeLoader register(String name, Path path) {

        libraries.add(
                new NativeLibrary(name, path)
        );

        return this;
    }

    public void loadAll() {

        for (NativeLibrary library : libraries) {
            library.load();
        }
    }

    public List<NativeLibrary> libraries() {
        return List.copyOf(libraries);
    }

    public NativeLibrary find(String name) {

        return libraries.stream()
                .filter(library -> library.name().equals(name))
                .findFirst()
                .orElse(null);
    }
}
