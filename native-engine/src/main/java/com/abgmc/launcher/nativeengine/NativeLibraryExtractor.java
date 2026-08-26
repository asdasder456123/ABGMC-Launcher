package com.abgmc.launcher.nativeengine;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class NativeLibraryExtractor {

    private static final String LIBRARY_NAME = "libabgmc_native.so";

    private NativeLibraryExtractor() {
    }

    public static Path extract(NativePlatform platform) {
        if (platform != NativePlatform.ANDROID_ARM64) {
            throw new IllegalStateException(
                    "Unsupported native platform: "
                            + platform.os()
                            + "/"
                            + platform.architecture()
            );
        }

        String resourcePath =
                "/native/"
                        + platform.architecture()
                        + "/"
                        + LIBRARY_NAME;

        try (InputStream input =
                     NativeLibraryExtractor.class.getResourceAsStream(resourcePath)) {

            if (input == null) {
                throw new IllegalStateException(
                        "Native library resource not found: " + resourcePath
                );
            }

            Path cacheDirectory = Path.of(
                    System.getProperty("java.io.tmpdir"),
                    "abgmc-native",
                    platform.architecture()
            );

            Files.createDirectories(cacheDirectory);

            Path output = cacheDirectory.resolve(LIBRARY_NAME);

            Files.copy(
                    input,
                    output,
                    StandardCopyOption.REPLACE_EXISTING
            );

            output.toFile().setReadable(true);
            output.toFile().setWritable(true);
            output.toFile().setExecutable(true);

            return output.toAbsolutePath().normalize();

        } catch (IOException error) {
            throw new IllegalStateException(
                    "Failed to extract native library",
                    error
            );
        }
    }
}
