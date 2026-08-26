package com.abgmc.launcher.core;

import java.nio.file.Path;

public final class LauncherPaths {

    private LauncherPaths() {}

    public static Path defaultHome() {
        return Path.of(
                System.getProperty("user.home"),
                ".abgmc"
        );
    }

    public static Path config() {
        return defaultHome().resolve("config");
    }

    public static Path logs() {
        return defaultHome().resolve("logs");
    }

    public static Path runtimes() {
        return defaultHome().resolve("runtimes");
    }

    public static Path instances() {
        return defaultHome().resolve("instances");
    }

    public static Path downloads() {
        return defaultHome().resolve("downloads");
    }
}
