package com.abgmc.launcher.nativeengine;

import com.abgmc.launcher.nativeengine.jni.NativeBridge;

public final class NativeEngine {

    private final NativePlatform platform;
    private final NativeLoader loader;

    private boolean initialized;

    public NativeEngine() {
        this.platform = NativePlatform.detect();
        this.loader = new NativeLoader();
    }

    public synchronized void initialize() {
        if (initialized) {
            return;
        }

        if (platform == NativePlatform.UNKNOWN) {
            throw new IllegalStateException(
                    "Unsupported native platform: "
                            + platform.os()
                            + "/"
                            + platform.architecture()
            );
        }

        NativeLibrary library = loader.find("abgmc_native");

        if (library == null) {
            java.nio.file.Path extracted =
                    NativeLibraryExtractor.extract(platform);

            library = loader.register(
                    "abgmc_native",
                    extracted
            ).find("abgmc_native");
        }

        library.load();
        initialized = true;
    }

    public NativePlatform platform() {
        return platform;
    }

    public NativeLoader loader() {
        return loader;
    }

    public boolean isInitialized() {
        return initialized;
    }

    public String nativePlatformName() {

        if (!initialized) {
            throw new IllegalStateException(
                    "Native engine is not initialized"
            );
        }

        return NativeBridge.platformName();
    }
}
