package com.abgmc.launcher.graphics.glfw;

public record GlfwWindow(
        long handle,
        int width,
        int height,
        String title
) {
    public boolean isValid() {
        return handle != 0;
    }
}
