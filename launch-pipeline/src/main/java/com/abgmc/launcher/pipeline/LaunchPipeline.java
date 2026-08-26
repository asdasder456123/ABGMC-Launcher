package com.abgmc.launcher.pipeline;

import com.abgmc.launcher.engine.LaunchCommand;
import com.abgmc.launcher.engine.LauncherEngine;
import com.abgmc.launcher.nativeengine.NativeEngine;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public final class LaunchPipeline {

    private final LauncherEngine launcherEngine;
    private final NativeEngine nativeEngine;
    private final ProcessMonitor processMonitor;

    public LaunchPipeline() {
        this.launcherEngine = new LauncherEngine();
        this.nativeEngine = new NativeEngine();
        this.processMonitor = new ProcessMonitor();

        String nativePath =
                System.getProperty("abgmc.native.path");

        if (nativePath != null && !nativePath.isBlank()) {
            nativeEngine.loader().register(
                    "abgmc_native",
                    Path.of(nativePath)
            );
        }
    }

    public LaunchContext prepare(
            com.abgmc.launcher.engine.LaunchRequest request,
            String mainClass,
            List<String> classpath
    ) {
        Objects.requireNonNull(request);
        Objects.requireNonNull(mainClass);

        LaunchContext context =
                new LaunchContext(request);

        try {
            context.stage(LaunchStage.VALIDATING);

            if (mainClass.isBlank()) {
                throw new IllegalArgumentException(
                        "Minecraft main class cannot be empty"
                );
            }

            context.stage(LaunchStage.PREPARING);

            LaunchCommand command =
                    launcherEngine.createCommand(
                            request,
                            mainClass,
                            classpath
                    );

            context.command(command);

        } catch (Throwable error) {
            context.failure(error);
            context.stage(LaunchStage.FAILED);
        }

        return context;
    }

    public LaunchContext start(
            LaunchContext context
    ) {
        return start(context, line -> {});
    }

    public LaunchContext start(
            LaunchContext context,
            Consumer<String> output
    ) {
        Objects.requireNonNull(context);
        Objects.requireNonNull(output);

        if (context.stage() == LaunchStage.FAILED) {
            return context;
        }

        try {
            context.stage(
                    LaunchStage.NATIVE_INITIALIZING
            );

            nativeEngine.initialize();

            context.stage(
                    LaunchStage.JVM_INITIALIZING
            );

            LaunchCommand command =
                    context.command();

            if (command == null) {
                throw new IllegalStateException(
                        "Launch command is not prepared"
                );
            }

            Process process =
                    new ProcessBuilder(
                            command.asProcessCommand()
                    )
                            .directory(
                                    command.workingDirectory()
                                            .toFile()
                            )
                            .redirectErrorStream(true)
                            .start();

            context.process(process);
            context.stage(
                    LaunchStage.MINECRAFT_STARTING
            );

            processMonitor.attach(
                    process,
                    output
            );

            context.stage(
                    LaunchStage.RUNNING
            );

        } catch (IOException | RuntimeException error) {
            context.failure(error);
            context.stage(LaunchStage.FAILED);
        }

        return context;
    }

    public void close() {
        processMonitor.close();
    }
}
