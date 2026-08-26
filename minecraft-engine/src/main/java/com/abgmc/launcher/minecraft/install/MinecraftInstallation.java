package com.abgmc.launcher.minecraft.install;

import com.abgmc.launcher.downloader.DownloadResult;

import java.nio.file.Path;
import java.util.List;

public record MinecraftInstallation(
        Path versionDirectory,
        Path versionJson,
        Path clientJar,
        List<DownloadResult> libraries
) {
    public MinecraftInstallation {
        libraries = List.copyOf(
                libraries == null ? List.of() : libraries
        );
    }
}
