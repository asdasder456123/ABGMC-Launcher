package com.abgmc.launcher.runtime;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public final class RuntimeManager {

    private final Path runtimeRoot;
    private final Map<String, JavaRuntime> runtimes = new LinkedHashMap<>();

    public RuntimeManager(Path runtimeRoot) {
        this.runtimeRoot = Objects.requireNonNull(runtimeRoot)
                .toAbsolutePath()
                .normalize();
    }

    public Path runtimeRoot() {
        return runtimeRoot;
    }

    public void register(JavaRuntime runtime) {
        Objects.requireNonNull(runtime);
        runtimes.put(runtime.id(), runtime);
    }

    public JavaRuntime get(String id) {
        return runtimes.get(id);
    }

    public Collection<JavaRuntime> all() {
        return java.util.List.copyOf(runtimes.values());
    }

    public boolean contains(String id) {
        return runtimes.containsKey(id);
    }

    public boolean isUsable(JavaRuntime runtime) {
        return Files.isRegularFile(runtime.javaExecutable())
                && Files.isExecutable(runtime.javaExecutable());
    }
}
