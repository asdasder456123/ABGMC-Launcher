package com.abgmc.launcher.downloader;

import java.nio.file.Path;

public record DownloadResult(
        Path file,
        long bytes,
        String sha1
) {}
