package com.abgmc.launcher.nativeengine.jni;

public final class NativeBridge {

    private NativeBridge() {
    }

    public static native String platformName();

    public static native String architecture();

    public static native boolean supportsVulkan();

    public static native boolean supportsOpenGL();

    public static native long createContext();

    public static native void destroyContext(long context);
}
