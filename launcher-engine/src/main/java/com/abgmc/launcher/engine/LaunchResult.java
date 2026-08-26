package com.abgmc.launcher.engine;

public record LaunchResult(
        boolean started,
        Process process,
        String error
) {
    public static LaunchResult success(Process process) {
        return new LaunchResult(true, process, null);
    }

    public static LaunchResult failure(String error) {
        return new LaunchResult(false, null, error);
    }
}
