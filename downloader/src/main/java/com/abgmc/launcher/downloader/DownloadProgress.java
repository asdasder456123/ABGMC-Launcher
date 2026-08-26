package com.abgmc.launcher.downloader;

public record DownloadProgress(
        long downloadedBytes,
        long totalBytes
) {
    public double percentage() {
        if (totalBytes <= 0) {
            return 0.0;
        }

        return (downloadedBytes * 100.0) / totalBytes;
    }
}
