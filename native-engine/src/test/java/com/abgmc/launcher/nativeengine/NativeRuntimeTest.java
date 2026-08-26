package com.abgmc.launcher.nativeengine;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NativeRuntimeTest {

    @Test
    void nativeApiIsAvailable() {
        NativeRuntime.load();

        assertTrue(NativeRuntime.isLoaded());
        assertEquals(1, NativeRuntime.init());
        assertEquals(
                "ABGMC Native 0.1.0",
                NativeRuntime.version()
        );
    }
}
