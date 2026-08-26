package com.abgmc.launcher.minecraft.launch;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class MinecraftClasspath {

    public List<String> build(
            List<Path> libraries,
            Path clientJar
    ) {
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

        if (clientJar != null) {
            result.add(
                    clientJar.toAbsolutePath()
                            .normalize()
                            .toString()
            );
        }

        return List.copyOf(result);
    }
}
