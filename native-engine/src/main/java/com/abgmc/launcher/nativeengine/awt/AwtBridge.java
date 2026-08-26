package com.abgmc.launcher.nativeengine.awt;

public final class AwtBridge {

    private boolean initialized;

    public void initialize() {
        initialized = true;
    }

    public boolean isInitialized() {
        return initialized;
    }

    public boolean isAvailable() {

        if (!initialized) {
            return false;
        }

        try {
            Class.forName("java.awt.GraphicsEnvironment");
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }
}
