package com.abgmc.launcher.graphics.android;

public final class AndroidGlfwNative {

    private static boolean loaded;

    private AndroidGlfwNative() {
    }

    public static synchronized void initialize() {

        if (loaded) {
            return;
        }

        System.loadLibrary("abgmc_android_glfw");
        loaded = true;
    }

    public static boolean isLoaded() {
        return loaded;
    }

    public static native String nativeBackend();

    public static native boolean nativeAvailable();
}
