package com.abgmc.launcher.nativeengine;

public enum NativePlatform {

    ANDROID_ARM64("android", "arm64-v8a"),
    ANDROID_ARM32("android", "armeabi-v7a"),
    UNKNOWN("unknown", "unknown");

    private final String os;
    private final String architecture;

    NativePlatform(String os, String architecture) {
        this.os = os;
        this.architecture = architecture;
    }

    public String os() {
        return os;
    }

    public String architecture() {
        return architecture;
    }

    public static NativePlatform detect() {
        String os = System.getProperty("os.name", "").toLowerCase();
        String arch = System.getProperty("os.arch", "").toLowerCase();

        if (os.contains("android") ||
                System.getProperty("java.runtime.name", "")
                        .toLowerCase()
                        .contains("android")) {

            if (arch.contains("aarch64") || arch.contains("arm64")) {
                return ANDROID_ARM64;
            }

            if (arch.contains("arm")) {
                return ANDROID_ARM32;
            }
        }

        return UNKNOWN;
    }
}
