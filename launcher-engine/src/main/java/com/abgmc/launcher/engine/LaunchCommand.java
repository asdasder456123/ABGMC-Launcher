package com.abgmc.launcher.engine;

import java.nio.file.Path;
import java.util.List;

public record LaunchCommand(
        Path executable,
        List<String> arguments,
        Path workingDirectory
) {
    public LaunchCommand {
        arguments = List.copyOf(
                arguments == null ? List.of() : arguments
        );
    }

    public List<String> asProcessCommand() {
        java.util.ArrayList<String> result = new java.util.ArrayList<>();
        result.add(executable.toString());
        result.addAll(arguments);
        return List.copyOf(result);
    }
}
