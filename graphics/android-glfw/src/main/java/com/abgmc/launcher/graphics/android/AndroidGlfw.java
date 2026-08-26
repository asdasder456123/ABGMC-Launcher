package com.abgmc.launcher.graphics.android;

import com.abgmc.launcher.graphics.glfw.GlfwRuntime;
import com.abgmc.launcher.graphics.glfw.GlfwWindow;

public final class AndroidGlfw extends GlfwRuntime {

    private AndroidWindow androidWindow;

    public AndroidWindow attachWindow(
            long nativeWindow,
            int width,
            int height
    ) {

        if (nativeWindow == 0) {
            throw new IllegalArgumentException(
                    "Android native window is null"
            );
        }

        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException(
                    "Invalid Android window dimensions"
            );
        }

        androidWindow = new AndroidWindow(
                nativeWindow,
                width,
                height
        );

        return androidWindow;
    }

    public AndroidWindow androidWindow() {
        return androidWindow;
    }

    public boolean hasAndroidWindow() {
        return androidWindow != null
                && androidWindow.isValid();
    }

    @Override
    public GlfwWindow createWindow(
            int width,
            int height,
            String title
    ) {

        if (!hasAndroidWindow()) {
            throw new IllegalStateException(
                    "No Android native window attached"
            );
        }

        return super.createWindow(
                width,
                height,
                title
        );
    }
}

