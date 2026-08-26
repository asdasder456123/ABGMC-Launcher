package com.abgmc.launcher.minecraft.metadata;

import com.abgmc.launcher.downloader.DownloadRequest;
import com.abgmc.launcher.downloader.FileDownloader;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class MinecraftVersionInstaller {

    private final FileDownloader downloader;

    public MinecraftVersionInstaller(FileDownloader downloader) {
        this.downloader = Objects.requireNonNull(downloader);
    }

    public Path downloadClient(
            String version,
            URI url,
            String sha1,
            VersionPaths paths
    ) {
        Objects.requireNonNull(version);
        Objects.requireNonNull(url);
        Objects.requireNonNull(paths);

        Path destination = paths.clientJar(version);

        try {
            Files.createDirectories(destination.getParent());

            downloader.download(
                    new DownloadRequest(url, destination, sha1)
            );

            return destination;
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Failed to download Minecraft client: " + version,
                    e
            );
        }
    }

    public Path downloadMetadata(
            String version,
            URI url,
            String sha1,
            VersionPaths paths
    ) {
        Objects.requireNonNull(version);
        Objects.requireNonNull(url);
        Objects.requireNonNull(paths);

        Path destination = paths.metadata(version);

        try {
            Files.createDirectories(destination.getParent());

            downloader.download(
                    new DownloadRequest(url, destination, sha1)
            );

            return destination;
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Failed to download Minecraft metadata: " + version,
                    e
            );
        }
    }
}
