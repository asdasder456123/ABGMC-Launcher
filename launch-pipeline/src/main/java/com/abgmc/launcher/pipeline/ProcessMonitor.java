package com.abgmc.launcher.pipeline;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class ProcessMonitor implements AutoCloseable {

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    public void attach(
            Process process,
            java.util.function.Consumer<String> output
    ) {
        Objects.requireNonNull(process);
        Objects.requireNonNull(output);

        executor.submit(() -> {
            try (BufferedReader reader =
                         new BufferedReader(
                                 new InputStreamReader(
                                         process.getInputStream()
                                 )
                         )) {

                String line;

                while ((line = reader.readLine()) != null) {
                    output.accept(line);
                }

            } catch (IOException ignored) {
                // Process termination may close the stream.
            }
        });
    }

    public void waitFor(
            Process process,
            java.util.function.IntConsumer exitCode
    ) {
        Objects.requireNonNull(process);
        Objects.requireNonNull(exitCode);

        executor.submit(() -> {
            try {
                int code = process.waitFor();
                exitCode.accept(code);
            } catch (InterruptedException error) {
                Thread.currentThread().interrupt();
            }
        });
    }

    @Override
    public void close() {
        executor.shutdownNow();
    }
}
