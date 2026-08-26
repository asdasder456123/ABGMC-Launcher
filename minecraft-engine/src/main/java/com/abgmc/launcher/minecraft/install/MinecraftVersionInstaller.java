package com.abgmc.launcher.minecraft.install;

import com.abgmc.launcher.downloader.DownloadManager;
import com.abgmc.launcher.downloader.DownloadRequest;
import com.abgmc.launcher.downloader.DownloadResult;
import com.abgmc.launcher.minecraft.MinecraftLibrary;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class MinecraftVersionInstaller {

    private final DownloadManager downloadManager;

    public MinecraftVersionInstaller() {
        this.downloadManager = new DownloadManager();
    }

    public MinecraftVersionInstaller(DownloadManager downloadManager) {
        this.downloadManager =
                Objects.requireNonNull(downloadManager, "downloadManager");
    }

    public DownloadResult downloadVersionJson(
            URI uri,
            Path destination
    ) throws Exception {
        return download(uri, destination, null);
    }

    public DownloadResult downloadClient(
            URI uri,
            Path destination,
            String sha1
    ) throws Exception {
        return download(uri, destination, sha1);
    }

    public List<DownloadResult> downloadLibraries(
            List<MinecraftLibrary> libraries,
            Path librariesDirectory
    ) throws Exception {

        Objects.requireNonNull(libraries, "libraries");
        Objects.requireNonNull(librariesDirectory, "librariesDirectory");

        List<DownloadResult> results = new ArrayList<>();

        Files.createDirectories(librariesDirectory);

        for (MinecraftLibrary library : libraries) {

            if (library == null) {
                continue;
            }

            Path destination = librariesDirectory.resolve(
                    library.artifactPath()
            ).normalize();

            if (!destination.startsWith(
                    librariesDirectory.toAbsolutePath().normalize()
            )) {
                throw new IllegalArgumentException(
                        "Library path escapes libraries directory: "
                                + library.artifactPath()
                );
            }

            if (Files.isRegularFile(destination)) {
                if (library.sha1() == null
                        || library.sha1().isBlank()) {
                    results.add(new DownloadResult(
                            destination,
                            Files.size(destination),
                            null
                    ));
                    continue;
                }
            }

            results.add(download(
                    URI.create(library.url()),
                    destination,
                    library.sha1()
            ));
        }

        return List.copyOf(results);
    }

    public DownloadResult download(
            URI uri,
            Path destination,
            String sha1
    ) throws Exception {

        Objects.requireNonNull(uri, "uri");
        Objects.requireNonNull(destination, "destination");

        Path absoluteDestination = destination
                .toAbsolutePath()
                .normalize();

        Path parent = absoluteDestination.getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }

        return downloadManager.download(
                new DownloadRequest(
                        uri,
                        absoluteDestination,
                        sha1
                )
        );
    }

    public void close() {
        downloadManager.close();
    }
}
