package com.abgmc.launcher.minecraft.metadata;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class ClasspathBuilder {

    public List<String> build(
            List<Path> libraries,
            Path clientJar
    ) {
        Objects.requireNonNull(clientJar);

        List<String> result = new ArrayList<>();

        if (libraries != null) {
            for (Path library : libraries) {
                if (library != null) {
                    result.add(
                            library.toAbsolutePath()
                                    .normalize()
                                    .toString()
                    );
                }
            }
        }

        result.add(
                clientJar.toAbsolutePath()
                        .normalize()
                        .toString()
        );

        return List.copyOf(result);
    }
}
