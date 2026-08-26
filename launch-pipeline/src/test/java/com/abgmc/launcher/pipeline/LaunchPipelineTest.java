package com.abgmc.launcher.pipeline;

import com.abgmc.launcher.core.LaunchProfile;
import com.abgmc.launcher.core.MinecraftInstance;
import com.abgmc.launcher.core.MinecraftVersion;
import com.abgmc.launcher.engine.LaunchRequest;
import com.abgmc.launcher.runtime.JavaRuntime;
import com.abgmc.launcher.runtime.RuntimeArchitecture;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LaunchPipelineTest {

    @Test
    void prepareBuildsMinecraftCommand() {

        MinecraftVersion version =
                new MinecraftVersion("1.21.1", "release");

        MinecraftInstance instance =
                new MinecraftInstance(
                        "test-instance",
                        version,
                        Path.of("test-instance")
                );

        LaunchProfile profile =
                new LaunchProfile(
                        "Test Profile",
                        instance,
                        2048,
                        List.of("-XX:+UseG1GC"),
                        List.of("--username", "Player")
                );

        JavaRuntime runtime =
                new JavaRuntime(
                        "java-test",
                        Path.of("/data/data/com.termux/files/usr/lib/jvm/java-21-openjdk"),
                        21,
                        RuntimeArchitecture.ARM64
                );

        LaunchRequest request =
                new LaunchRequest(profile, runtime);

        LaunchPipeline pipeline =
                new LaunchPipeline();

        LaunchContext context =
                pipeline.prepare(
                        request,
                        "net.minecraft.client.main.Main",
                        List.of(
                                Path.of("minecraft.jar").toAbsolutePath().toString()
                        )
                );

        assertEquals(
                LaunchStage.PREPARING,
                context.stage()
        );

        assertNotNull(context.command());

        List<String> command =
                context.command().asProcessCommand();

        assertTrue(
                command.stream().anyMatch(
                        value -> value.equals("-Xmx2048M")
                )
        );

        assertTrue(
                command.stream().anyMatch(
                        value -> value.equals("net.minecraft.client.main.Main")
                )
        );

        assertTrue(
                command.stream().anyMatch(
                        value -> value.equals("--username")
                )
        );
    }
}
