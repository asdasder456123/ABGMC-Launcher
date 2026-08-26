package com.abgmc.launcher.minecraft.metadata;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class LibraryResolver {

    public List<Path> resolve(
            List<LibraryInfo> libraries,
            Path librariesDirectory
    ) {
        Objects.requireNonNull(librariesDirectory);

        List<Path> result = new ArrayList<>();

        if (libraries == null) {
            return List.of();
        }

        for (LibraryInfo library : libraries) {
            if (library == null ||
                    library.name() == null ||
                    library.name().isBlank()) {
                continue;
            }

            Path path = librariesDirectory.resolve(
                    library.mavenPath()
            );

            result.add(
                    path.toAbsolutePath()
                            .normalize()
            );
        }

        return List.copyOf(result);
    }

    public record LibraryInfo(String name) {

        public String mavenPath() {
            String[] parts = name.split(":");

            if (parts.length < 3) {
                throw new IllegalArgumentException(
                        "Invalid Maven library coordinate: " + name
                );
            }

            String group = parts[0].replace('.', '/');
            String artifact = parts[1];
            String version = parts[2];

            return group + "/" +
                    artifact + "/" +
                    version + "/" +
                    artifact + "-" +
                    version + ".jar";
        }
    }
}
