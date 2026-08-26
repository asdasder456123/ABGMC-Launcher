package com.abgmc.launcher.core;

public final class ABGMCLauncher {

    public static final String NAME = "ABGMC Launcher";
    public static final String VERSION = "0.1.0";

    private ABGMCLauncher() {}

    public static String getName() {
        return NAME;
    }

    public static String getVersion() {
        return VERSION;
    }

    public static String getFullVersion() {
        return NAME + " " + VERSION;
    }
}
