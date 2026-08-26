package com.abgmc.launcher.runtime;

import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public record JavaRuntime(
        String id,
        Path javaHome,
        int majorVersion,
        RuntimeArchitecture architecture
) {
    public JavaRuntime {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(javaHome, "javaHome");
        Objects.requireNonNull(architecture, "architecture");

        if (id.isBlank()) {
            throw new IllegalArgumentException("Runtime ID cannot be empty");
        }

        if (majorVersion <= 0) {
            throw new IllegalArgumentException("Invalid Java version");
        }
    }

    public Path javaExecutable() {
        return javaHome.resolve("bin").resolve(
                isWindows() ? "java.exe" : "java"
        );
    }

    private boolean isWindows() {
        return System.getProperty("os.name")
                .toLowerCase()
                .contains("win");
    }

    public List<String> baseCommand() {
        return List.of(javaExecutable().toString());
    }
}
