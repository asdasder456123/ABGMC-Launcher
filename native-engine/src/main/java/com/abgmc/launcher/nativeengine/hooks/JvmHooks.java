package com.abgmc.launcher.nativeengine.hooks;

public final class JvmHooks {

    private boolean initialized;

    public void initialize() {
        initialized = true;
    }

    public boolean isInitialized() {
        return initialized;
    }

    public void beforeJvmStart() {
        ensureInitialized();
    }

    public void afterJvmStart() {
        ensureInitialized();
    }

    private void ensureInitialized() {
        if (!initialized) {
            throw new IllegalStateException(
                    "JVM hooks are not initialized"
            );
        }
    }
}
