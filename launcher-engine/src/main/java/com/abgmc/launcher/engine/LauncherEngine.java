package com.abgmc.launcher.engine;

import com.abgmc.launcher.core.LaunchProfile;
import com.abgmc.launcher.core.MinecraftInstance;
import com.abgmc.launcher.runtime.JavaRuntime;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class LauncherEngine {

    /**
     * Creates the Java command used to launch Minecraft.
     *
     * The actual process is started by LaunchPipeline.
     */
    public LaunchCommand createCommand(
            LaunchRequest request,
            String mainClass,
            List<String> classpath
    ) {
        Objects.requireNonNull(request, "request");
        Objects.requireNonNull(mainClass, "mainClass");

        if (mainClass.isBlank()) {
            throw new IllegalArgumentException(
                    "Minecraft main class cannot be empty"
            );
        }

        LaunchProfile profile = request.profile();
        JavaRuntime runtime = request.runtime();
        MinecraftInstance instance = profile.getInstance();

        Objects.requireNonNull(instance, "profile.instance");

        Path workingDirectory = instance.getDirectory()
                .toAbsolutePath()
                .normalize();

        List<String> arguments = new ArrayList<>();

        // JVM memory
        arguments.add("-Xms256M");
        arguments.add("-Xmx" + profile.getMemoryMb() + "M");

        // User supplied JVM arguments
        arguments.addAll(profile.getJvmArguments());

        // Minecraft classpath
        if (classpath != null && !classpath.isEmpty()) {
            arguments.add("-cp");
            arguments.add(buildClasspath(classpath));
        }

        // Minecraft main class
        arguments.add(mainClass);

        // Game arguments
        arguments.addAll(profile.getGameArguments());

        return new LaunchCommand(
                runtime.javaExecutable(),
                arguments,
                workingDirectory
        );
    }

    private String buildClasspath(List<String> classpath) {
        Objects.requireNonNull(classpath, "classpath");

        String separator =
                System.getProperty("path.separator");

        return classpath.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .reduce(
                        (left, right) ->
                                left + separator + right
                )
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Classpath cannot be empty"
                        )
                );
    }
}
