package com.abgmc.launcher.minecraft.launch;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class MinecraftCommandBuilder {

    public List<String> build(
            Path javaExecutable,
            MinecraftLaunchConfiguration configuration
    ) {
        Objects.requireNonNull(javaExecutable);
        Objects.requireNonNull(configuration);

        List<String> command = new ArrayList<>();

        command.add(javaExecutable.toString());

        command.add("-Xms256M");

        for (String argument : configuration.jvmArguments()) {
            if (argument != null && !argument.isBlank()) {
                command.add(argument);
            }
        }

        List<String> classpath = new MinecraftClasspath()
                .build(
                        configuration.libraries(),
                        configuration.clientJar()
                );

        if (!classpath.isEmpty()) {
            command.add("-cp");
            command.add(
                    String.join(
                            System.getProperty(
                                    "path.separator"
                            ),
                            classpath
                    )
            );
        }

        command.add(configuration.mainClass());

        command.addAll(configuration.gameArguments());

        return List.copyOf(command);
    }
}
