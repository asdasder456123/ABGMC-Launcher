package com.abgmc.launcher.runtime;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class RuntimeValidator {

    private RuntimeValidator() {
    }

    public static void validate(JavaRuntime runtime) {
        Objects.requireNonNull(runtime, "runtime");

        Path executable = runtime.javaExecutable();

        if (executable == null) {
            throw new IllegalStateException("Java executable is null");
        }

        if (!Files.isRegularFile(executable)) {
            throw new IllegalStateException(
                    "Java executable not found: " + executable
            );
        }

        if (!Files.isExecutable(executable)) {
            throw new IllegalStateException(
                    "Java executable is not executable: " + executable
            );
        }
    }
}
