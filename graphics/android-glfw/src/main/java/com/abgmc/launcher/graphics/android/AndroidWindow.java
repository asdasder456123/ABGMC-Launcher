package com.abgmc.launcher.graphics.android;

public record AndroidWindow(
        long nativeHandle,
        int width,
        int height
) {
    public boolean isValid() {
        return nativeHandle != 0;
    }
}
