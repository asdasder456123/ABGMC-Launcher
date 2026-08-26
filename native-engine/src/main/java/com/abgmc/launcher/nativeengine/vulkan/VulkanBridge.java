package com.abgmc.launcher.nativeengine.vulkan;

public final class VulkanBridge {

    private boolean initialized;

    public void initialize() {
        initialized = true;
    }

    public boolean isInitialized() {
        return initialized;
    }

    public boolean isSupported() {

        if (!initialized) {
            return false;
        }

        String version = System.getProperty(
                "vulkan.version",
                ""
        );

        return !version.isBlank();
    }
}
