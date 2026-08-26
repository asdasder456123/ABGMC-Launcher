package com.abgmc.launcher.graphics.lwjgl;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class LwjglNative {

    private final List<Path> nativePaths = new ArrayList<>();

    public void addNativePath(Path path) {
        if (path != null && !nativePaths.contains(path)) {
            nativePaths.add(path);
        }
    }

    public List<Path> nativePaths() {
        return List.copyOf(nativePaths);
    }

    public boolean contains(Path path) {
        return nativePaths.contains(path);
    }
}
