package com.abgmc.launcher.nativeengine;

public final class NativeRuntime {

    private static boolean loaded;

    private NativeRuntime() {
    }

    public static synchronized void load() {
        if (loaded) {
            return;
        }

        System.loadLibrary("abgmc_native");
        loaded = true;
    }

    public static native int init();

    public static native String version();

    public static boolean isLoaded() {
        return loaded;
    }
}
