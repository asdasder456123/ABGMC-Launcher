package com.abgmc.launcher.nativeengine.hooks;

public final class NativeHooks {

    private boolean initialized;

    public void initialize() {
        initialized = true;
    }

    public boolean isInitialized() {
        return initialized;
    }

    public void beforeNativeLoad() {
        ensureInitialized();
    }

    public void afterNativeLoad() {
        ensureInitialized();
    }

    private void ensureInitialized() {
        if (!initialized) {
            throw new IllegalStateException(
                    "Native hooks are not initialized"
            );
        }
    }
}
