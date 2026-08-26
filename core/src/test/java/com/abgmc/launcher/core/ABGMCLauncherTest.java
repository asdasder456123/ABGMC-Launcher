package com.abgmc.launcher.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ABGMCLauncherTest {

    @Test
    void launcherMetadataIsValid() {
        assertEquals("ABGMC Launcher", ABGMCLauncher.getName());
        assertEquals("0.1.0", ABGMCLauncher.getVersion());
        assertEquals(
            "ABGMC Launcher 0.1.0",
            ABGMCLauncher.getFullVersion()
        );
    }
}
