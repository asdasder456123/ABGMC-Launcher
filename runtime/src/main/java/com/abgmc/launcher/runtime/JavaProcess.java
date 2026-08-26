package com.abgmc.launcher.runtime;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class JavaProcess {

    private final JavaRuntime runtime;

    public JavaProcess(JavaRuntime runtime) {
        this.runtime = Objects.requireNonNull(runtime);
    }

    public Process start(
            List<String> arguments,
            Path workingDirectory,
            Map<String, String> environment
    ) throws IOException {

        List<String> command = new ArrayList<>();
        command.add(runtime.javaExecutable().toString());
        command.addAll(arguments);

        ProcessBuilder builder = new ProcessBuilder(command);

        if (workingDirectory != null) {
            builder.directory(workingDirectory.toFile());
        }

        if (environment != null) {
            builder.environment().putAll(environment);
        }

        builder.redirectErrorStream(true);

        return builder.start();
    }

    public JavaRuntime runtime() {
        return runtime;
    }
}
