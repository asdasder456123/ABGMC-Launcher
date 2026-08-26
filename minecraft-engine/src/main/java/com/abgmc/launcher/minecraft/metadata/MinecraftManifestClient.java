package com.abgmc.launcher.minecraft.metadata;

import com.abgmc.launcher.downloader.DownloadRequest;
import com.abgmc.launcher.downloader.FileDownloader;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class MinecraftManifestClient {

    public static final URI MANIFEST = URI.create(
            "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json"
    );

    private final FileDownloader downloader;

    public MinecraftManifestClient(FileDownloader downloader) {
        this.downloader = Objects.requireNonNull(downloader);
    }

    public Path download(Path destination) {
        Objects.requireNonNull(destination);

        try {
            Path parent = destination.toAbsolutePath().normalize().getParent();

            if (parent != null) {
                Files.createDirectories(parent);
            }

            downloader.download(
                    new DownloadRequest(MANIFEST, destination, null)
            );

            return destination;
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Failed to download Minecraft version manifest",
                    e
            );
        }
    }
}
