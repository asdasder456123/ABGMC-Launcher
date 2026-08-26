package com.abgmc.launcher.nativeengine.linker;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class AndroidLinker implements LinkerHook {

    private final List<Path> directories = new ArrayList<>();

    @Override
    public void initialize(List<Path> nativeDirectories) {

        directories.clear();

        if (nativeDirectories != null) {
            for (Path path : nativeDirectories) {
                if (path != null && Files.isDirectory(path)) {
                    directories.add(path);
                }
            }
        }
    }

    @Override
    public Path resolve(String libraryName) {

        if (libraryName == null || libraryName.isBlank()) {
            return null;
        }

        String fileName = libraryName;

        if (!fileName.startsWith("lib")) {
            fileName = "lib" + fileName;
        }

        if (!fileName.endsWith(".so")) {
            fileName += ".so";
        }

        for (Path directory : directories) {

            Path candidate = directory.resolve(fileName);

            if (Files.isRegularFile(candidate)) {
                return candidate;
            }
        }

        return null;
    }

    @Override
    public boolean exists(String libraryName) {
        return resolve(libraryName) != null;
    }
}
