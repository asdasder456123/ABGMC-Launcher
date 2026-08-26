package com.abgmc.launcher.graphics.glfw;

import java.util.concurrent.atomic.AtomicLong;

public class GlfwRuntime {

    private final AtomicLong handles = new AtomicLong(1);

    private boolean initialized;

    public void initialize() {

        if (initialized) {
            return;
        }

        initialized = true;
    }

    public boolean isInitialized() {
        return initialized;
    }

    public GlfwWindow createWindow(
            int width,
            int height,
            String title
    ) {

        if (!initialized) {
            throw new IllegalStateException(
                    "GLFW is not initialized"
            );
        }

        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException(
                    "Window dimensions must be positive"
            );
        }

        long handle = handles.getAndIncrement();

        return new GlfwWindow(
                handle,
                width,
                height,
                title == null ? "ABGMC Launcher" : title
        );
    }

    public void destroyWindow(GlfwWindow window) {

        if (window == null || !window.isValid()) {
            return;
        }

        // Native implementation will be connected later.
    }

    public void terminate() {
        initialized = false;
    }
}
