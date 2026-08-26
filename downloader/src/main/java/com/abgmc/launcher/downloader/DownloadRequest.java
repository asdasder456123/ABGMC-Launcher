package com.abgmc.launcher.downloader;

import java.net.URI;
import java.nio.file.Path;
import java.util.Objects;

public record DownloadRequest(
        URI uri,
        Path destination,
        String expectedSha1
) {
    public DownloadRequest {
        Objects.requireNonNull(uri, "uri");
        Objects.requireNonNull(destination, "destination");

        if (expectedSha1 != null && expectedSha1.isBlank()) {
            expectedSha1 = null;
        }
    }

    public DownloadRequest(String url, Path destination, String expectedSha1) {
        this(URI.create(url), destination, expectedSha1);
    }
}
