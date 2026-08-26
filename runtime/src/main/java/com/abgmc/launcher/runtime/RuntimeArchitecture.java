package com.abgmc.launcher.runtime;

public enum RuntimeArchitecture {

    ARM64("aarch64"),
    ARM32("arm"),
    X86("x86"),
    X86_64("x86_64"),
    UNKNOWN("unknown");

    private final String identifier;

    RuntimeArchitecture(String identifier) {
        this.identifier = identifier;
    }

    public String identifier() {
        return identifier;
    }

    public static RuntimeArchitecture current() {
        String arch = System.getProperty("os.arch", "")
                .toLowerCase();

        return switch (arch) {
            case "aarch64", "arm64" -> ARM64;
            case "arm", "armv7l" -> ARM32;
            case "x86" -> X86;
            case "amd64", "x86_64" -> X86_64;
            default -> UNKNOWN;
        };
    }
}
