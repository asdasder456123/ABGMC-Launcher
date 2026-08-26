package com.abgmc.launcher.graphics.lwjgl;

public final class LwjglRuntime {

    private final LwjglConfiguration configuration;
    private final LwjglNative nativeLoader;

    private boolean initialized;

    public LwjglRuntime(LwjglConfiguration configuration) {
        this.configuration = configuration;
        this.nativeLoader = new LwjglNative();
    }

    public void initialize() {

        if (initialized) {
            return;
        }

        if (configuration.version() == null
                || configuration.version().isBlank()) {
            throw new IllegalStateException(
                    "LWJGL version is not configured"
            );
        }

        initialized = true;
    }

    public boolean isInitialized() {
        return initialized;
    }

    public LwjglConfiguration configuration() {
        return configuration;
    }

    public LwjglNative nativeLoader() {
        return nativeLoader;
    }
}
