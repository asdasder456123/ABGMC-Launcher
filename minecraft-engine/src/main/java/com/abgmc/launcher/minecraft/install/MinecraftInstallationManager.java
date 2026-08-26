package com.abgmc.launcher.minecraft.install;

import com.abgmc.launcher.downloader.DownloadResult;
import com.abgmc.launcher.minecraft.MinecraftLibrary;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public final class MinecraftInstallationManager {

    private final MinecraftVersionInstaller installer;

    public MinecraftInstallationManager() {
        this.installer = new MinecraftVersionInstaller();
    }

    public MinecraftInstallationManager(
            MinecraftVersionInstaller installer
    ) {
        this.installer =
                Objects.requireNonNull(installer, "installer");
    }

    public MinecraftInstallation install(
            String versionId,
            Path versionsDirectory,
            URI versionJsonUri,
            URI clientUri,
            String clientSha1,
            List<MinecraftLibrary> libraries,
            Path librariesDirectory
    ) throws Exception {

        Objects.requireNonNull(versionId, "versionId");
        Objects.requireNonNull(versionsDirectory, "versionsDirectory");
        Objects.requireNonNull(versionJsonUri, "versionJsonUri");
        Objects.requireNonNull(clientUri, "clientUri");

        if (versionId.isBlank()) {
            throw new IllegalArgumentException(
                    "Version ID cannot be empty"
            );
        }

        Path versionDirectory =
                versionsDirectory.resolve(versionId)
                        .toAbsolutePath()
                        .normalize();

        Files.createDirectories(versionDirectory);

        Path versionJson = versionDirectory.resolve(
                versionId + ".json"
        );

        Path clientJar = versionDirectory.resolve(
                versionId + ".jar"
        );

        installer.downloadVersionJson(
                versionJsonUri,
                versionJson
        );

        installer.downloadClient(
                clientUri,
                clientJar,
                clientSha1
        );

        List<DownloadResult> libraryResults =
                installer.downloadLibraries(
                        libraries,
                        librariesDirectory
                );

        return new MinecraftInstallation(
                versionDirectory,
                versionJson,
                clientJar,
                libraryResults
        );
    }

    public void close() {
        installer.close();
    }
}
