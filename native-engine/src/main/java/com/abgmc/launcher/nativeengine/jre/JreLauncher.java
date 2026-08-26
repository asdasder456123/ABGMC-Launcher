package com.abgmc.launcher.nativeengine.jre;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class JreLauncher {

    public List<String> createCommand(
            Path javaExecutable,
            List<String> jvmArguments,
            String mainClass,
            List<String> gameArguments
    ) {

        if (javaExecutable == null) {
            throw new IllegalArgumentException(
                    "Java executable is required"
            );
        }

        if (mainClass == null || mainClass.isBlank()) {
            throw new IllegalArgumentException(
                    "Main class is required"
            );
        }

        List<String> command = new ArrayList<>();

        command.add(javaExecutable.toString());

        if (jvmArguments != null) {
            command.addAll(jvmArguments);
        }

        command.add(mainClass);

        if (gameArguments != null) {
            command.addAll(gameArguments);
        }

        return List.copyOf(command);
    }
}
