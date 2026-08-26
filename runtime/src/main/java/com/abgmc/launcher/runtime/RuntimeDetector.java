package com.abgmc.launcher.runtime;

import java.nio.file.Files;
import java.nio.file.Path;

public final class RuntimeDetector {

    private RuntimeDetector() {}

    public static JavaRuntime current() {

        Path javaHome = Path.of(
                System.getProperty("java.home")
        ).toAbsolutePath().normalize();

        String id = "system-java-" +
                System.getProperty("java.version", "unknown");

        int major = parseMajor(
                System.getProperty("java.version", "0")
        );

        return new JavaRuntime(
                id,
                javaHome,
                major,
                RuntimeArchitecture.current()
        );
    }

    private static int parseMajor(String version) {

        if (version.startsWith("1.")) {
            version = version.substring(2);
        }

        int dot = version.indexOf('.');
        int dash = version.indexOf('-');

        int end = version.length();

        if (dot >= 0) {
            end = Math.min(end, dot);
        }

        if (dash >= 0) {
            end = Math.min(end, dash);
        }

        try {
            return Integer.parseInt(version.substring(0, end));
        } catch (NumberFormatException ignored) {
            return 0;
        }
    }
}
