package com.abgmc.launcher.graphics.lwjgl;

public record LwjglConfiguration(
        String version,
        boolean debug,
        boolean nativeLoading
) {
    public static LwjglConfiguration defaults() {
        return new LwjglConfiguration(
                "3.3.x",
                false,
                true
        );
    }
}
