package com.abgmc.launcher.pipeline;

public record LaunchResult(
        boolean started,
        boolean running,
        int exitCode,
        Throwable error
) {
    public static LaunchResult success() {
        return new LaunchResult(
                true,
                true,
                -1,
                null
        );
    }

    public static LaunchResult finished(int exitCode) {
        return new LaunchResult(
                true,
                false,
                exitCode,
                null
        );
    }

    public static LaunchResult failure(Throwable error) {
        return new LaunchResult(
                false,
                false,
                -1,
                error
        );
    }
}
